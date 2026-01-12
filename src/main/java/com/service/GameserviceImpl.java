package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.Game;
import com.repository.GameRepository;

@Service
public class GameserviceImpl implements GameService {
	
	@Autowired
	private GameRepository repository;

	@Override
	public Game createGame(Game game) {
		game.setStatus("STARTED");
		return repository.save(game);
	}

	@Override
	public List<Game> getAllGames() {
		return repository.findAll();
	}

}
