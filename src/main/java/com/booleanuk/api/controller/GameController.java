package com.booleanuk.api.controller;

import com.booleanuk.api.model.Game;
import com.booleanuk.api.model.User;
import com.booleanuk.api.repository.GameRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("games")
public class GameController {
    private final GameRepository gameRepository;

    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    record PostGame(String title, String genre, String publisher, int releaseYear, boolean isEarlyAccess) {}

    @GetMapping("/{id}")
    public ResponseEntity<Game> getById(@PathVariable("id") Integer id){
        Game game = gameRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found")
        );
        return ResponseEntity.ok(game);
    }

    @GetMapping
    public ResponseEntity<List<Game>> getAll(){
        return ResponseEntity.ok(gameRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Game> create(@RequestBody PostGame request){
        Game game = new Game(request.title, request.genre, request.publisher, request.releaseYear, false);
        return new ResponseEntity<>(gameRepository.save(game), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Game> update(@PathVariable int id, @RequestBody PostGame request){
        Game game = this.gameRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found")
        );

        game.setTitle(request.title);
        game.setGenre(request.genre);
        game.setPublisher(request.publisher);
        game.setReleaseYear(request.releaseYear);
        game.setEarlyAccess(request.isEarlyAccess);
        return new ResponseEntity<>(gameRepository.save(game), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Game> delete(@PathVariable int id){
        Game game = this.gameRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        );
        this.gameRepository.delete(game);
        return new ResponseEntity<>(game, HttpStatus.OK);
    }
}
