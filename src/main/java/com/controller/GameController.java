package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.model.Game;
import com.service.GameService;

@RestController
@RequestMapping("/api/games")
public class GameController {
	
	@Autowired
	private GameService gameService;
	
	@PostMapping
	public Game createGame(@RequestBody Game game) {
		return gameService.createGame(game);
		
	}
	@GetMapping
	public List<Game> getAllGames() {
		return gameService.getAllGames();
	}

}
