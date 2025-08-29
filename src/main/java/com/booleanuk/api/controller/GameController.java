package com.booleanuk.api.controller;

import com.booleanuk.api.dto.GameDTO;
import com.booleanuk.api.model.Game;
import com.booleanuk.api.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("games")
public class GameController {

    @Autowired
    private GameRepository repository;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Game create(@RequestBody GameDTO dto) {
        Game game = new Game(
                dto.getTitle(),
                dto.getGenre(),
                dto.getPublisher(),
                dto.getDeveloper(),
                dto.getReleaseYear(),
                dto.isEarlyAccess());

        return this.repository.save(game);
    }

    @GetMapping
    public List<Game> getAll() {
        return this.repository.findAll();
    }

    @GetMapping("/{id}")
    public Game getById(@PathVariable int id) {
        return this.repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Game> updateGame(@PathVariable int id, @RequestBody GameDTO dto) {

        Game game = this.repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Not found"));

        game.setTitle(dto.getTitle());
        game.setGenre(dto.getGenre());
        game.setPublisher(dto.getPublisher());
        game.setDeveloper(dto.getDeveloper());
        game.setReleaseYear(dto.getReleaseYear());
        game.setEarlyAccess(dto.isEarlyAccess());

        return new ResponseEntity<Game>(this.repository.save(game), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Game> deleteGameById(@PathVariable int id) {
        Game gameToDelete = this.repository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Not found"));

        this.repository.delete(gameToDelete);
        return ResponseEntity.ok(gameToDelete);
    }


}
