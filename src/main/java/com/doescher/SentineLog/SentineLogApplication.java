package com.doescher.SentineLog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SentineLogApplication {

	public static void main(String[] args) {
		SpringApplication.run(SentineLogApplication.class, args);
	}

}
