package com.javatechie.DAO;

import java.util.List;

import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.javatechie.model.Player;

@Repository
public interface PlayerDAO extends MongoRepository<Player, String> {
	
	//1. find the players who has runs more than 10000
	
	
	@Aggregation(pipeline = {"{$match:{runs:{$gte:?0}}}"})
	List<Player> findByPlayerAndruns( Double runs);
}
