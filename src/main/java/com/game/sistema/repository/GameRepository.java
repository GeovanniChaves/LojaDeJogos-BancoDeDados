package com.game.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.game.sistema.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {

}
