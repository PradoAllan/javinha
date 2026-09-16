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
    private static final int RESUMO_CONTRATOS_PAGE_SIZE = 3;
    private static final String STATUS_CIENCIA_AUTORIZACAO = "CIÊNCIA E AUTORIZAÇÃO";
    private static final List<String> STATUS_INSTITUICOES_ORDEM = List.of("RETIFICACAO DOS ARQUIVOS", "PEDIDO DE AJUSTES");
    private static final Map<String, String> STATUS_INSTITUICOES_EMOJI = Map.of(
            "RETIFICACAO DOS ARQUIVOS", "📝",
            "PEDIDO DE AJUSTES", "🔧");
    private static final Map<String, String> STATUS_INSTITUICOES_LABEL = Map.of(
            "RETIFICACAO DOS ARQUIVOS", "Retificação dos arquivos",
            "PEDIDO DE AJUSTES", "Pedido de ajustes");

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
            newKb.setReplyMarkup(buildContratosKeyboard("c:", contratos));
        } else if (data.startsWith("oi:")) {
            String instituicaoId = data.substring(3);
            List<Contratos> contratos = contratoRepository.findByInstituicaoParceiraId(instituicaoId);
            newTxt.setText("<b>Selecione o Contrato:</b>");
            newKb.setReplyMarkup(buildContratosKeyboard("oc:", contratos));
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
        } else if (data.startsWith("oc:")) {
            String contratoId = data.substring(3);
            List<Desbloqueios> desbloqueios = desbloqueioRepository.findByProcessoInstrutivoId(contratoId);
            String numeroContrato = contratoRepository.findById(contratoId)
                    .map(Contratos::getNumeroInstrumento)
                    .orElse(contratoId);
            newTxt.setText(buildResumoDesbloqueios(numeroContrato, desbloqueios));
            var verMais = InlineKeyboardButton.builder()
                    .text("Ver mais informações")
                    .callbackData("od:" + contratoId + ":0")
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
            newTxt.setText(buildDetalhesDesbloqueios(numeroContrato, desbloqueios.size(), cienciaAutorizacao, pagina, "ciência e autorização"));
            newKb.setReplyMarkup(buildDetalhesKeyboard("d:", contratoId, cienciaAutorizacao.size(), pagina, DETALHES_PAGE_SIZE));
        } else if (data.startsWith("od:")) {
            String[] partes = data.substring(3).split(":");
            String contratoId = partes[0];
            int pagina = Integer.parseInt(partes[1]);
            List<Desbloqueios> desbloqueios = desbloqueioRepository.findByProcessoInstrutivoId(contratoId);
            String numeroContrato = contratoRepository.findById(contratoId)
                    .map(Contratos::getNumeroInstrumento)
                    .orElse(contratoId);
            List<Desbloqueios> retificacaoAjustes = desbloqueios.stream()
                    .filter(d -> STATUS_INSTITUICOES_EMOJI.containsKey(d.getStatus()))
                    .sorted(Comparator.comparing(Desbloqueios::getNumeroOficio, Comparator.nullsLast(Comparator.naturalOrder())))
                    .toList();
            newTxt.setText(buildDetalhesInstituicoes(numeroContrato, desbloqueios.size(), retificacaoAjustes, pagina));
            newKb.setReplyMarkup(buildDetalhesKeyboard("od:", contratoId, retificacaoAjustes.size(), pagina, DETALHES_PAGE_SIZE));
        } else if (data.startsWith("ri:")) {
            String instituicaoId = data.substring(3);
            List<Contratos> contratos = contratoRepository.findByInstituicaoParceiraId(instituicaoId);
            List<Desbloqueios> desbloqueios = desbloqueioRepository.findByProcessoInstrutivo_InstituicaoParceira_Id(instituicaoId);
            newTxt.setText(buildResumoInstituicao(instituicaoId, contratos.size(), desbloqueios));
            var verMais = InlineKeyboardButton.builder()
                    .text("Ver mais informações")
                    .callbackData("rd:" + instituicaoId + ":0")
                    .build();
            newKb.setReplyMarkup(InlineKeyboardMarkup.builder().keyboardRow(List.of(verMais)).build());
        } else if (data.startsWith("rd:")) {
            String[] partes = data.substring(3).split(":");
            String instituicaoId = partes[0];
            int pagina = Integer.parseInt(partes[1]);
            List<Contratos> contratos = contratoRepository.findByInstituicaoParceiraId(instituicaoId);
            List<Desbloqueios> desbloqueios = desbloqueioRepository.findByProcessoInstrutivo_InstituicaoParceira_Id(instituicaoId);
            newTxt.setText(buildDetalhesResumoInstituicao(instituicaoId, contratos, desbloqueios, pagina));
            newKb.setReplyMarkup(buildDetalhesKeyboard("rd:", instituicaoId, contratos.size(), pagina, RESUMO_CONTRATOS_PAGE_SIZE));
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
        return "<b>Comandos disponíveis</b>\n\n"
                + "Clique no 'Menu' no canto inferior esquerdo para escolher um comando.\n\n"
                + "<b>/comissoes</b>\n"
                + "1. Escolha a instituição na lista (as com contrato vigente aparecem primeiro).\n"
                + "2. Escolha o contrato desejado (🟢 vigente, 🔴 não vigente).\n"
                + "3. O bot mostra o total de desbloqueios daquele contrato, separados por status.\n"
                + "4. 'Ver mais informações' detalha os ofícios com status Ciência e Autorização.\n\n"
                + "<b>/instituicoes</b>\n"
                + "1. Mesmo fluxo do /comissoes (instituição → contrato → resumo por status).\n"
                + "2. 'Ver mais informações' detalha os ofícios com status Retificação dos Arquivos (📝) e Pedido de Ajustes (🔧).\n\n"
                + "<b>/desbloqueios</b>\n"
                + "1. Escolha a instituição na lista.\n"
                + "2. O bot mostra um resumo geral: total de contratos, total de desbloqueios e a contagem por status.\n"
                + "3. 'Ver mais informações' detalha esses números por contrato (🟢 vigente, 🔴 não vigente).";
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

    private String buildContagemPorStatus(List<Desbloqueios> desbloqueios) {
        Map<String, Long> porStatus = desbloqueios.stream()
                .collect(Collectors.groupingBy(
                        d -> d.getStatus() != null ? d.getStatus() : "(sem status)",
                        Collectors.counting()));

        StringBuilder texto = new StringBuilder();
        porStatus.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .forEach(entry -> texto.append(entry.getKey()).append(" -> ").append(entry.getValue()).append("\n"));
        return texto.toString();
    }

    private String buildResumoInstituicao(String instituicaoId, int totalContratos, List<Desbloqueios> desbloqueios) {
        StringBuilder texto = new StringBuilder();
        texto.append("<b>Instituição:</b> ").append(instituicaoId).append("\n");
        texto.append("<b>Total de contratos:</b> ").append(totalContratos).append("\n");
        texto.append("<b>Total de desbloqueios:</b> ").append(desbloqueios.size()).append("\n\n");
        texto.append(buildContagemPorStatus(desbloqueios));
        return texto.toString();
    }

    private String buildDetalhesResumoInstituicao(String instituicaoId, List<Contratos> contratos, List<Desbloqueios> desbloqueios, int pagina) {
        List<Contratos> ordenados = contratos.stream()
                .sorted(Comparator.comparing(contrato -> !Boolean.TRUE.equals(contrato.getVigente())))
                .toList();

        int totalPaginas = Math.max(1, (int) Math.ceil(ordenados.size() / (double) RESUMO_CONTRATOS_PAGE_SIZE));
        int paginaAtual = Math.max(0, Math.min(pagina, totalPaginas - 1));
        int inicio = paginaAtual * RESUMO_CONTRATOS_PAGE_SIZE;
        int fim = Math.min(inicio + RESUMO_CONTRATOS_PAGE_SIZE, ordenados.size());

        Map<String, List<Desbloqueios>> porContrato = desbloqueios.stream()
                .collect(Collectors.groupingBy(d -> d.getProcessoInstrutivo().getId()));

        StringBuilder texto = new StringBuilder();
        texto.append("<b>Instituição:</b> ").append(instituicaoId).append("\n");
        texto.append("<b>Total de contratos:</b> ").append(ordenados.size()).append("\n");
        texto.append("<b>Total de desbloqueios:</b> ").append(desbloqueios.size()).append("\n\n");

        for (Contratos contrato : ordenados.subList(inicio, fim)) {
            String numero = contrato.getNumeroInstrumento() != null ? contrato.getNumeroInstrumento() : contrato.getId();
            String emoji = Boolean.TRUE.equals(contrato.getVigente()) ? "🟢" : "🔴";
            List<Desbloqueios> doContrato = porContrato.getOrDefault(contrato.getId(), List.of());
            texto.append(emoji).append(" <b>Contrato:</b> ").append(numero).append("\n");
            texto.append("<b>Total de desbloqueios:</b> ").append(doContrato.size()).append("\n");
            texto.append(buildContagemPorStatus(doContrato));
            texto.append("\n");
        }

        if (totalPaginas > 1) {
            texto.append("Página ").append(paginaAtual + 1).append("/").append(totalPaginas);
        }

        return texto.toString();
    }

    private String buildDetalhesDesbloqueios(String numeroContrato, int totalGeral, List<Desbloqueios> filtrados, int pagina, String statusLabel) {
        int totalPaginas = Math.max(1, (int) Math.ceil(filtrados.size() / (double) DETALHES_PAGE_SIZE));
        int paginaAtual = Math.max(0, Math.min(pagina, totalPaginas - 1));
        int inicio = paginaAtual * DETALHES_PAGE_SIZE;
        int fim = Math.min(inicio + DETALHES_PAGE_SIZE, filtrados.size());

        StringBuilder texto = new StringBuilder();
        texto.append("<b>Contrato:</b> ").append(numeroContrato).append("\n");
        texto.append("<b>Total:</b> ").append(totalGeral).append(" desbloqueios\n");
        texto.append("<b>Status:</b> ").append(statusLabel).append(" -> ").append(filtrados.size()).append("\n\n");

        for (Desbloqueios d : filtrados.subList(inicio, fim)) {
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

    private String buildDetalhesInstituicoes(String numeroContrato, int totalGeral, List<Desbloqueios> filtrados, int pagina) {
        int totalPaginas = Math.max(1, (int) Math.ceil(filtrados.size() / (double) DETALHES_PAGE_SIZE));
        int paginaAtual = Math.max(0, Math.min(pagina, totalPaginas - 1));
        int inicio = paginaAtual * DETALHES_PAGE_SIZE;
        int fim = Math.min(inicio + DETALHES_PAGE_SIZE, filtrados.size());

        Map<String, Long> porStatus = filtrados.stream()
                .collect(Collectors.groupingBy(Desbloqueios::getStatus, Collectors.counting()));

        StringBuilder texto = new StringBuilder();
        texto.append("<b>Contrato:</b> ").append(numeroContrato).append("\n");
        texto.append("<b>Total:</b> ").append(totalGeral).append(" desbloqueios\n");
        for (String status : STATUS_INSTITUICOES_ORDEM) {
            long count = porStatus.getOrDefault(status, 0L);
            texto.append(STATUS_INSTITUICOES_EMOJI.get(status)).append(" ")
                    .append(STATUS_INSTITUICOES_LABEL.get(status)).append(" -> ").append(count).append("\n");
        }
        texto.append("\n");

        for (Desbloqueios d : filtrados.subList(inicio, fim)) {
            String emoji = STATUS_INSTITUICOES_EMOJI.getOrDefault(d.getStatus(), "");
            texto.append(emoji).append(" <b>Ofício:</b> ").append(valorOu(d.getNumeroOficio())).append("\n");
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

    private InlineKeyboardMarkup buildDetalhesKeyboard(String prefix, String id, int totalItens, int pagina, int pageSize) {
        int totalPaginas = Math.max(1, (int) Math.ceil(totalItens / (double) pageSize));
        int paginaAtual = Math.max(0, Math.min(pagina, totalPaginas - 1));

        List<InlineKeyboardButton> navegacao = new ArrayList<>();
        if (paginaAtual > 0) {
            navegacao.add(InlineKeyboardButton.builder()
                    .text("⬅ Anterior")
                    .callbackData(prefix + id + ":" + (paginaAtual - 1))
                    .build());
        }
        if (paginaAtual < totalPaginas - 1) {
            navegacao.add(InlineKeyboardButton.builder()
                    .text("Próxima ➡")
                    .callbackData(prefix + id + ":" + (paginaAtual + 1))
                    .build());
        }

        var builder = InlineKeyboardMarkup.builder();
        if (!navegacao.isEmpty()) {
            builder.keyboardRow(navegacao);
        }
        return builder.build();
    }

    private InlineKeyboardMarkup buildInstituicoesKeyboard(String prefix, List<Instituicao> instituicoes) {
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
                    .callbackData(prefix + instituicao.getId())
                    .build();
            builder.keyboardRow(List.of(button));
        }
        return builder.build();
    }

    private InlineKeyboardMarkup buildContratosKeyboard(String prefix, List<Contratos> contratos) {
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
                    .callbackData(prefix + contrato.getId())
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
            if (message.getText().equals("/comissoes")) {
                List<Instituicao> instituicoes = instituicaoRepository.findAll();
                sendMenu(userId, "<b>Selecione a Instituição:</b>", buildInstituicoesKeyboard("i:", instituicoes));
            }
            else if (message.getText().equals("/instituicoes")) {
                List<Instituicao> instituicoes = instituicaoRepository.findAll();
                sendMenu(userId, "<b>Selecione a Instituição:</b>", buildInstituicoesKeyboard("oi:", instituicoes));
            }
            else if (message.getText().equals("/desbloqueios")) {
                List<Instituicao> instituicoes = instituicaoRepository.findAll();
                sendMenu(userId, "<b>Selecione a Instituição:</b>", buildInstituicoesKeyboard("ri:", instituicoes));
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
