package com.javatechie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javatechie.model.Player;
import com.javatechie.model.PlayerDTO;
import com.javatechie.service.PlayerService;

@RestController
@RequestMapping("/players")
public class PlayerController {

	
	@Autowired
	private PlayerService playerService;
	
	@GetMapping
	public List<Player> fetchAllPlayers()
	{
		return playerService.getAllPlayers();
	}
	
	@GetMapping(path = "/{id}")
	public Player fetchPLayerById(@PathVariable("id") String id)
	{
		return playerService.findPlayer(id);
	}
	
	@GetMapping(path="/runs/{runs}")
	public List<Player> fetchPlayerByRuns(@PathVariable("runs") Double runs)
	{
		return playerService.findPlayerAndRuns(runs);
	}
	
	@GetMapping(path="/country/{country}")
	public PlayerDTO fetchRunsByCountry(@PathVariable("country") String country)
	{
		return playerService.findPlayerMatchAndGroupBy(country);
	}
	
	
}
