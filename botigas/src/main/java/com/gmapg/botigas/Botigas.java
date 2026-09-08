package com.gmapg.botigas;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.springframework.beans.factory.annotation.Value;

public class Botigas extends TelegramLongPollingBot {

    @Value("${API_TOKEN}")
    private String secretApiToken;

    @Override 
    public String getBotUsername() {
        return "apradoBot";
    }

    @Override
    public String getBotToken() {
        return getSecretApiToken();
    }

    @Override
    public void onUpdateReceived(Update update) {
        System.out.println(update);
    }

    public String getSecretApiToken() {
        return this.secretApiToken;
    }

}
