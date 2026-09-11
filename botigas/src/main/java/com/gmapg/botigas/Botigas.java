package com.gmapg.botigas;

import java.util.List;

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

public class Botigas extends TelegramLongPollingBot {

    private final String secretApiToken;
    private final String[] allowedUsers;

    private boolean screaming = false;

    private InlineKeyboardMarkup keyboardM1;
    private InlineKeyboardMarkup keyboardM2;

    public Botigas(String secretApiToken, String allowedUsers) {
        this.secretApiToken = secretApiToken;
        this.allowedUsers = allowedUsers.split(",");
        for (String users: this.allowedUsers)
            System.out.println(users);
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
                .messageId(msgId).text("").build();

        EditMessageReplyMarkup newKb = EditMessageReplyMarkup.builder()
                .chatId(id.toString()).messageId(msgId).build();                           

        if(data.equals("next")) {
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
            throw new RuntimeException(e);
        }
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
            return;
        }

        if (screaming)
            scream(userId, message);
        else
            copyMessage(userId, message.getMessageId());
    }

}
