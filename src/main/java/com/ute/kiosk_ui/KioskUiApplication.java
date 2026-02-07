package com.ute.kiosk_ui;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class  KioskUiApplication {

	@Value("${spring.data.mongodb.uri}")
			private String mongoUri;

	public static void main(String[] args) {
		SpringApplication.run(KioskUiApplication.class, args);
	}

	@PostConstruct
	public void logMongoUri() {
		System.out.println("=================================");
		System.out.println("MONGO URI = " + mongoUri);
		System.out.println("=================================");
	}
}
	