package com.javatechie.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.annotation.Collation;

@Collation(value = "player")
public class Player {
	
	@Id
	private String playerId;
	private String playerName;
	private String country;
	private double runs;
	private Integer rating;
	
	public Player(String playerId, String playerName, String country, double runs, Integer rating) {
		super();
		this.playerId = playerId;
		this.playerName = playerName;
		this.country = country;
		this.runs = runs;
		this.rating =rating;
	}

	public String getPlayerId() {
		return playerId;
	}

	public void setPlayerId(String playerId) {
		this.playerId = playerId;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public double getRuns() {
		return runs;
	}

	public void setRuns(double runs) {
		this.runs = runs;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}
	
	public Integer getRating() {
		return rating;
	}
	
	
	
	
	
	
	

}
