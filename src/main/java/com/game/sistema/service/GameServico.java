package com.game.sistema.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.game.sistema.model.Game;
import com.game.sistema.repository.GameRepository;

@Service
public class GameServico {

    @Autowired
    private GameRepository repository;

    // salva no banco
    public Game adicionarGame(Game game) {
        return repository.save(game);
    }

    // busca no banco
    public List<Game> listarGames() {
        return repository.findAll();
    }
}