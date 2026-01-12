package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "game")
public class Game {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String playerWhite;
	private String playerBlack;
	private String status;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPlayerWhite() {
		return playerWhite;
	}
	public void setPlayerWhite(String playerWhite) {
		this.playerWhite = playerWhite;
	}
	public String getPlayerBlack() {
		return playerBlack;
	}
	public void setPlayerBlack(String playerBlack) {
		this.playerBlack = playerBlack;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	

}
