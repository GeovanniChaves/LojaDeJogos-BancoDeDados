package com.game.sistema.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.game.sistema.model.Game;
import com.game.sistema.service.GameServico;

@RestController
@RequestMapping("/games")
public class GameController {

    @Autowired
    private GameServico service;

    @PostMapping
    public Game adicionar(@RequestBody Game game) {
        return service.adicionarGame(game);
    }

    @GetMapping
    public List<Game> listar() {
        return service.listarGames();
    }
}
