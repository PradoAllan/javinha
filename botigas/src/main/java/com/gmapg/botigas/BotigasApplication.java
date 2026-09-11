package com.gmapg.botigas;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@SpringBootApplication
public class BotigasApplication {

	public static void main(String[] args) throws TelegramApiException {
		Dotenv dotenv = Dotenv.configure().systemProperties().load();
		String apiToken = dotenv.get("API_TOKEN");
		String allowedUsers = dotenv.get("TELEGRAM_ALLOWED_USERS");

		TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
		botsApi.registerBot(new Botigas(apiToken, allowedUsers));
		SpringApplication.run(BotigasApplication.class, args);
	}

}
