package com.gmapg.botigas;

import java.util.ArrayList;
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

    private static final int DETALHES_PAGE_SIZE = 5;
    private static final String STATUS_CIENCIA_AUTORIZACAO = "CIÊNCIA E AUTORIZAÇÃO";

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
            var verMais = InlineKeyboardButton.builder()
                    .text("Ver mais informações")
                    .callbackData("d:" + contratoId + ":0")
                    .build();
            newKb.setReplyMarkup(InlineKeyboardMarkup.builder().keyboardRow(List.of(verMais)).build());
        } else if (data.startsWith("d:")) {
            String[] partes = data.substring(2).split(":");
            String contratoId = partes[0];
            int pagina = Integer.parseInt(partes[1]);
            List<Desbloqueios> desbloqueios = desbloqueioRepository.findByProcessoInstrutivoId(contratoId);
            String numeroContrato = contratoRepository.findById(contratoId)
                    .map(Contratos::getNumeroInstrumento)
                    .orElse(contratoId);
            List<Desbloqueios> cienciaAutorizacao = desbloqueios.stream()
                    .filter(d -> STATUS_CIENCIA_AUTORIZACAO.equals(d.getStatus()))
                    .sorted(Comparator.comparing(Desbloqueios::getNumeroOficio, Comparator.nullsLast(Comparator.naturalOrder())))
                    .toList();
            newTxt.setText(buildDetalhesDesbloqueios(numeroContrato, desbloqueios.size(), cienciaAutorizacao, pagina));
            newKb.setReplyMarkup(buildDetalhesKeyboard(contratoId, cienciaAutorizacao.size(), pagina));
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

    private String buildHelpText() {
        return "<b>Como consultar os desbloqueios</b>\n\n"
                + "1. Clique no 'Menu' no canto inferior esquerdo para começar.\n"
                + "2. Selecione a funcionalidade /desbloqueios.\n"
                + "3. Escolha a instituição na lista (as com contrato vigente aparecem primeiro).\n"
                + "4. Escolha o contrato desejado (🟢 vigente, 🔴 não vigente).\n"
                + "5. O bot mostra o total de desbloqueios daquele contrato, separados por status.";
    }

    private String buildResumoDesbloqueios(String numeroContrato, List<Desbloqueios> desbloqueios) {
        Map<String, Long> porStatus = desbloqueios.stream()
                .collect(Collectors.groupingBy(
                        d -> d.getStatus() != null ? d.getStatus() : "(sem status)",
                        Collectors.counting()));

        StringBuilder resumo = new StringBuilder();
        resumo.append("<b>Contrato ").append(numeroContrato).append("</b>\n");
        resumo.append("<b>Total:</b> ").append(desbloqueios.size()).append(" desbloqueio(s)\n\n");

        porStatus.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry -> resumo.append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n"));

        return resumo.toString();
    }

    private String buildDetalhesDesbloqueios(String numeroContrato, int totalGeral, List<Desbloqueios> cienciaAutorizacao, int pagina) {
        int totalPaginas = Math.max(1, (int) Math.ceil(cienciaAutorizacao.size() / (double) DETALHES_PAGE_SIZE));
        int paginaAtual = Math.max(0, Math.min(pagina, totalPaginas - 1));
        int inicio = paginaAtual * DETALHES_PAGE_SIZE;
        int fim = Math.min(inicio + DETALHES_PAGE_SIZE, cienciaAutorizacao.size());

        StringBuilder texto = new StringBuilder();
        texto.append("<b>Contrato:</b> ").append(numeroContrato).append("\n");
        texto.append("<b>Total:</b> ").append(totalGeral).append(" desbloqueios\n");
        texto.append("<b>Status:</b> ciência e autorização -> ").append(cienciaAutorizacao.size()).append("\n\n");

        for (Desbloqueios d : cienciaAutorizacao.subList(inicio, fim)) {
            texto.append("<b>Ofício:</b> ").append(valorOu(d.getNumeroOficio())).append("\n");
            texto.append("  <b>SEI:</b> ").append(valorOu(d.getProcessoRio())).append("\n");
            texto.append("  <b>Ações:</b> ").append(valorOu(d.getAcoesModulos())).append("\n");
            texto.append("  <b>Solicitante:</b> ").append(valorOu(d.getTipoJustificativa())).append("\n\n");
        }

        if (totalPaginas > 1) {
            texto.append("Página ").append(paginaAtual + 1).append("/").append(totalPaginas);
        }

        return texto.toString();
    }

    private String valorOu(String valor) {
        return valor != null ? valor : "-";
    }

    private InlineKeyboardMarkup buildDetalhesKeyboard(String contratoId, int totalDesbloqueios, int pagina) {
        int totalPaginas = Math.max(1, (int) Math.ceil(totalDesbloqueios / (double) DETALHES_PAGE_SIZE));
        int paginaAtual = Math.max(0, Math.min(pagina, totalPaginas - 1));

        List<InlineKeyboardButton> navegacao = new ArrayList<>();
        if (paginaAtual > 0) {
            navegacao.add(InlineKeyboardButton.builder()
                    .text("⬅ Anterior")
                    .callbackData("d:" + contratoId + ":" + (paginaAtual - 1))
                    .build());
        }
        if (paginaAtual < totalPaginas - 1) {
            navegacao.add(InlineKeyboardButton.builder()
                    .text("Próxima ➡")
                    .callbackData("d:" + contratoId + ":" + (paginaAtual + 1))
                    .build());
        }

        var builder = InlineKeyboardMarkup.builder();
        if (!navegacao.isEmpty()) {
            builder.keyboardRow(navegacao);
        }
        return builder.build();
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
            if (message.getText().equals("/desbloqueios")) {
                List<Instituicao> instituicoes = instituicaoRepository.findAll();
                sendMenu(userId, "<b>Selecione a Instituição:</b>", buildInstituicoesKeyboard(instituicoes));
            }
            else if (message.getText().equals("/help"))
                sendMenu(userId, buildHelpText(), null);
            return;
        }

        if (screaming)
            scream(userId, message);
        else
            copyMessage(userId, message.getMessageId());
    }

}
