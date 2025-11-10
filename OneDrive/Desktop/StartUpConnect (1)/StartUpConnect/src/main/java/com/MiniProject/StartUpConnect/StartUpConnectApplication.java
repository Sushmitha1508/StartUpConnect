package com.MiniProject.StartUpConnect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StartUpConnectApplication {

	public static void main(String[] args) {
		SpringApplication.run(StartUpConnectApplication.class, args);
	}

}
