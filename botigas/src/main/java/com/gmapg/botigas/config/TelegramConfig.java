package com.gmapg.botigas.config;

import com.gmapg.botigas.Botigas;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;

@Configuration 
public class TelegramConfig {

    @Bean
    public TelegramClient telegramClient(@Value("${API_TOKEN}") String token) {
        return new OkHttpTelegramClient(token);
    }

    @Bean(destroyMethod = "close")
    public TelegramBotsLongPollingApplication telegramBotsApplication() {
        return new TelegramBotsLongPollingApplication();
    }

    @Bean
    public ApplicationRunner registerBot(
                TelegramBotsLongPollingApplication botsApplication,
                Botigas botigas,
                @Value("${API_TOKEN}") String token) {
        return args -> botsApplication.registerBot(token, botigas);
    }
}
