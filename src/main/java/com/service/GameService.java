package com.service;

import java.util.List;

import com.model.Game;

public interface GameService {
	Game createGame(Game game);
	List<Game>getAllGames();

}
