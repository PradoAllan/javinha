package com.gmapg.botigas;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Botigas extends TelegramLongPollingBot {

    private final String secretApiToken;

    public Botigas(String secretApiToken) {
        this.secretApiToken = secretApiToken;
    }

    public void sendText(Long who, String what) {
        SendMessage sm = SendMessage.builder().chatId(who.toString()).text(what).build();

        try {
            execute(sm);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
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
        System.out.println(update);
        System.out.println("FROM: " + update.getMessage().getFrom().getFirstName() + " MESSAGE: " + update.getMessage().getText());
        String response = "Olá, " + update.getMessage().getFrom().getFirstName();

        sendText(update.getMessage().getChatId(), response);
    }

}
