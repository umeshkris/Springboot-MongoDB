package com.javatechie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.match;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.newAggregation;
import static org.springframework.data.mongodb.core.aggregation.Aggregation.group;

import org.springframework.stereotype.Service;

import com.javatechie.DAO.PlayerDAO;
import com.javatechie.model.Player;
import com.javatechie.model.PlayerDTO;

@Service
public class PlayerService {
	
	
	@Autowired
	private PlayerDAO playerDAO;
	
	private MongoTemplate mongoTemplate;
	
	
	public PlayerService(MongoTemplate template)
	{
		this.mongoTemplate=template;
	}
	
	
	
	public List<Player> getAllPlayers()
	{
		return playerDAO.findAll();
	}
	
	
	public Player findPlayer(String id)
	{
			
		return playerDAO.findById(id).get();
	}
	
	public List<Player> findPlayerAndRuns(Double runs)
	{
		//return playerDAO.findByPlayerAndruns(runs);
		
		//1. create stage of pipeline
		
		MatchOperation matchOperation = match( new Criteria("runs").gte(runs));
		
		//2. create a aggregration pipeline
		
		Aggregation aggregation = newAggregation(matchOperation);
		
		AggregationResults<Player> aggregationResults = mongoTemplate.aggregate(aggregation, "player",Player.class);
		
		return aggregationResults.getMappedResults();
	}
	
	public PlayerDTO findPlayerMatchAndGroupBy(String country)
	{
		//1. Match criteria 
		MatchOperation matchOperation= match(new Criteria("country").is(country));
		
		//2. Group by condition
		GroupOperation groupOperation = group("country")
										.count().as("totalPlayers")
										.sum("runs").as("totalRuns")
										.avg("runs").as("avgRuns");

		//3 . aggregate the the conditions
		
		Aggregation aggregation  = newAggregation(matchOperation,groupOperation);
		
		//4 . finally aggregate the results...
		AggregationResults<PlayerDTO> aggregationResults = mongoTemplate.
									  aggregate(aggregation, "player",PlayerDTO.class);
		
		return aggregationResults.getUniqueMappedResult();
	}
	

}
