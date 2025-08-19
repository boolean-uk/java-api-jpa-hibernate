package com.booleanuk.api.controller;

import com.booleanuk.api.model.Game;
import com.booleanuk.api.repository.GameRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("games")
public class GameController {
    private final GameRepository repository;

    public GameController(GameRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<Game>> getAll() {
        return ResponseEntity.ok(this.repository.findAll());
    }

    @GetMapping("{id}")
    public Game getById(@PathVariable("id") Integer id) {
        return this.repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Could not find game with that id."));
    }

    record PostGame(String title, String genre, String publisher, String developer, int releaseYear, boolean isEarlyAccess) {}

    //@ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<Game> create(@RequestBody GameController.PostGame request) {
        Game game = new Game(request.title(), request.genre(), request.publisher(), request.developer(), request.releaseYear(), request.isEarlyAccess());
        return new ResponseEntity<>(this.repository.save(game), HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<Game> updateGame(@PathVariable int id, @RequestBody GameController.PostGame game) {
        Game gameToUpdate = this.repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Could not find game with that id."));
        gameToUpdate.setTitle(game.title());
        gameToUpdate.setGenre(game.genre());
        gameToUpdate.setPublisher(game.publisher());
        gameToUpdate.setDeveloper(game.developer());
        gameToUpdate.setReleaseYear(game.releaseYear());
        gameToUpdate.setEarlyAccess(game.isEarlyAccess());
        return new ResponseEntity<>(this.repository.save(gameToUpdate), HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Game> deleteGame(@PathVariable int id) {
        Game gameToDelete = this.repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Could not find game with that id."));
        this.repository.delete(gameToDelete);
        return ResponseEntity.ok(gameToDelete);
    }
}
