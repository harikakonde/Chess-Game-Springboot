package com.chess;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.chess", "com.controller", "com.service", "com.repository", "com.model", "com.websocket"})
@EntityScan("com.model")
@EnableJpaRepositories("com.repository")
public class ChessGameApplication {
	public static void main(String[] args) {
		SpringApplication.run(ChessGameApplication.class, args);
	}
}



