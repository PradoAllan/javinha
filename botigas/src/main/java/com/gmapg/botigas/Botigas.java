package com.gmapg.botigas;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;

public class Botigas extends TelegramLongPollingBot {

    private final String secretApiToken;

    public Botigas(String secretApiToken) {
        this.secretApiToken = secretApiToken;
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
    }

}
