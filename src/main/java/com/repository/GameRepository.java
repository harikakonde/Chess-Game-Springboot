package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {

}
