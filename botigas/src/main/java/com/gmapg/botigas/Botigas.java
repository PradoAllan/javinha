package com.gmapg.botigas;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.CopyMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import com.gmapg.botigas.model.Contratos;
import com.gmapg.botigas.model.Desbloqueios;
import com.gmapg.botigas.model.Instituicao;
import com.gmapg.botigas.repository.ContratoRepository;
import com.gmapg.botigas.repository.DesbloqueioRepository;
import com.gmapg.botigas.repository.InstituicaoRepository;

@Component
public class Botigas extends TelegramLongPollingBot {

    private final String secretApiToken;
    private final String[] allowedUsers;
    private final InstituicaoRepository instituicaoRepository;
    private final ContratoRepository contratoRepository;
    private final DesbloqueioRepository desbloqueioRepository;

    private boolean screaming = false;

    private InlineKeyboardMarkup keyboardM1;
    private InlineKeyboardMarkup keyboardM2;

    public Botigas(
            @Value("${API_TOKEN}") String secretApiToken,
            @Value("${TELEGRAM_ALLOWED_USERS}") String allowedUsers,
            InstituicaoRepository instituicaoRepository,
            ContratoRepository contratoRepository,
            DesbloqueioRepository desbloqueioRepository) {
        this.secretApiToken = secretApiToken;
        this.allowedUsers = allowedUsers.split(",");
        this.instituicaoRepository = instituicaoRepository;
        this.contratoRepository = contratoRepository;
        this.desbloqueioRepository = desbloqueioRepository;
    }

    public void sendText(Long who, String what) {
        SendMessage sm = SendMessage.builder().chatId(who.toString()).text(what).build();

        try {
            execute(sm);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    public void sendMenu(Long who, String txt, InlineKeyboardMarkup kb) {
        SendMessage sm = SendMessage.builder().chatId(who.toString())
                            .parseMode("HTML").text(txt)
                            .replyMarkup(kb).build();
        
        try {
            execute(sm);
        }
        catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    public void copyMessage(Long who, Integer msgId) {
        CopyMessage cm = CopyMessage.builder()
                .fromChatId(who.toString())
                .chatId(who.toString())
                .messageId(msgId)
                .build();
        
        try {
            execute(cm);   
        }
        catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    private void scream(Long id, Message msg) {
        if (msg.hasText())
            sendText(id, msg.getText().toUpperCase());
        else
            copyMessage(id, msg.getMessageId());
        screaming = false;
    }

    private void buttonTap(Long id, String queryId, String data, int msgId) {
        EditMessageText newTxt = EditMessageText.builder()
                .chatId(id.toString())
                .parseMode("HTML")
                .messageId(msgId).text("").build();

        EditMessageReplyMarkup newKb = EditMessageReplyMarkup.builder()
                .chatId(id.toString()).messageId(msgId).build();

        if (data.startsWith("i:")) {
            String instituicaoId = data.substring(2);
            List<Contratos> contratos = contratoRepository.findByInstituicaoParceiraId(instituicaoId);
            newTxt.setText("<b>Selecione o Contrato:</b>");
            newKb.setReplyMarkup(buildContratosKeyboard(contratos));
        } else if (data.startsWith("c:")) {
            String contratoId = data.substring(2);
            List<Desbloqueios> desbloqueios = desbloqueioRepository.findByProcessoInstrutivoId(contratoId);
            String numeroContrato = contratoRepository.findById(contratoId)
                    .map(Contratos::getNumeroInstrumento)
                    .orElse(contratoId);
            newTxt.setText(buildResumoDesbloqueios(numeroContrato, desbloqueios));
            newKb.setReplyMarkup(InlineKeyboardMarkup.builder().build());
        } else if(data.equals("next")) {
            newTxt.setText("MENU 2");
            newKb.setReplyMarkup(keyboardM2);
        } else if(data.equals("back")) {
            newTxt.setText("MENU 1");
            newKb.setReplyMarkup(keyboardM1);
        }

        AnswerCallbackQuery close = AnswerCallbackQuery.builder()
                .callbackQueryId(queryId).build();

        try {
            execute(close);
            execute(newTxt);
            execute(newKb);
        }
        catch (TelegramApiException e) {
            if (e.getMessage() != null && e.getMessage().contains("message is not modified")) {
                return;
            }
            throw new RuntimeException(e);
        }
    }

    private String buildResumoDesbloqueios(String numeroContrato, List<Desbloqueios> desbloqueios) {
        Map<String, Long> porStatus = desbloqueios.stream()
                .collect(Collectors.groupingBy(
                        d -> d.getStatus() != null ? d.getStatus() : "(sem status)",
                        Collectors.counting()));

        StringBuilder resumo = new StringBuilder();
        resumo.append("<b>Contrato ").append(numeroContrato).append("</b>\n");
        resumo.append("Total: ").append(desbloqueios.size()).append(" desbloqueio(s)\n\n");

        porStatus.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry -> resumo.append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n"));

        return resumo.toString();
    }

    private InlineKeyboardMarkup buildInstituicoesKeyboard(List<Instituicao> instituicoes) {
        Set<String> instituicoesComContratoVigente = contratoRepository.findByVigenteTrue().stream()
                .map(contrato -> contrato.getInstituicaoParceira().getId())
                .collect(Collectors.toSet());

        List<Instituicao> ordenadas = instituicoes.stream()
                .sorted(Comparator.comparing(instituicao -> !instituicoesComContratoVigente.contains(instituicao.getId())))
                .toList();

        var builder = InlineKeyboardMarkup.builder();
        for (Instituicao instituicao : ordenadas) {
            var button = InlineKeyboardButton.builder()
                    .text(instituicao.getId())
                    .callbackData("i:" + instituicao.getId())
                    .build();
            builder.keyboardRow(List.of(button));
        }
        return builder.build();
    }

    private InlineKeyboardMarkup buildContratosKeyboard(List<Contratos> contratos) {
        List<Contratos> ordenados = contratos.stream()
                .sorted(Comparator.comparing(contrato -> !Boolean.TRUE.equals(contrato.getVigente())))
                .toList();

        var builder = InlineKeyboardMarkup.builder();
        for (Contratos contrato : ordenados) {
            String emoji = Boolean.TRUE.equals(contrato.getVigente()) ? "🟢 " : "🔴 ";
            String numero = contrato.getNumeroInstrumento() != null ? contrato.getNumeroInstrumento() : contrato.getId();
            String label = emoji + numero;
            var button = InlineKeyboardButton.builder()
                    .text(label)
                    .callbackData("c:" + contrato.getId())
                    .build();
            builder.keyboardRow(List.of(button));
        }
        return builder.build();
    }

    private boolean isUserAuthenticated(Long id) {
        for (String userId: allowedUsers) {
            if (userId.equals(id.toString())) {
                return true;
            }
        }
        return false;
    }

    private User extractSender(Update update) {
        if (update.hasCallbackQuery())
            return update.getCallbackQuery().getFrom();
        if (update.hasMessage())
            return update.getMessage().getFrom();
        return null;
    }

    @Override
    public String getBotUsername() {
        return "apradoBot";
    }

    @Override
    public String getBotToken() {
        return secretApiToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        // Some buttons
        // Text o que o user ve
        // callback data é o que vai ser enviado para a aplicação no próximo update. Informa o que o user clicou
        // url é um botao com um link que sera aberto pelo user
        var next = InlineKeyboardButton.builder()
                    .text("Next").callbackData("next")
                    .build();
        var back = InlineKeyboardButton.builder()
                    .text("Back").callbackData("back")
                    .build();
        var url = InlineKeyboardButton.builder()
                    .text("Tutorial")
                    .url("https://core.telegram.org/bots/api")
                    .build();
        
        keyboardM1 = InlineKeyboardMarkup.builder()
                        .keyboardRow(List.of(next)).build();
        keyboardM2 = InlineKeyboardMarkup.builder()
                        .keyboardRow(List.of(back))
                        .keyboardRow(List.of(url))
                        .build();
        
        // Inicio da funcionalidade
        var sender = extractSender(update);
        if (sender == null)
            return;

        var userId = sender.getId();

        if (!isUserAuthenticated(userId)) {
            sendText(userId, sender.getFirstName() + " Id: " + userId + " Not allowed.");
            return;
        }

        // Forma como verificamos se o user clicou em algum botao do menu
        // o .getCallBackQuery() pega as informações existentes do clique do user
        // .getData() é quem informa qual botao o user clicou
        if (update.hasCallbackQuery()) {
            var query = update.getCallbackQuery();
            var msgId = query.getMessage().getMessageId();
            buttonTap(userId, query.getId(), query.getData(), msgId);
            return;
        }

        if (!update.hasMessage() || !update.getMessage().hasText())
            return;

        var message = update.getMessage();

        if (message.isCommand()) {
            if (message.getText().equals("/scream"))
                screaming = true;
            else if (message.getText().equals("/whisper"))
                screaming = false;
            else if (message.getText().equals("/menu"))
                sendMenu(userId, "<b>Menu 1</b>", keyboardM1);
            else if (message.getText().equals("/desbloqueios")) {
                List<Instituicao> instituicoes = instituicaoRepository.findAll();
                sendMenu(userId, "<b>Selecione a Instituição:</b>", buildInstituicoesKeyboard(instituicoes));
            }
            return;
        }

        if (screaming)
            scream(userId, message);
        else
            copyMessage(userId, message.getMessageId());
    }

}
