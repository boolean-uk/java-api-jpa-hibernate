package com.booleanuk.api.controller;

import com.booleanuk.api.model.User;
import com.booleanuk.api.model.UserDto;
import com.booleanuk.api.repository.UserRepository;
import com.booleanuk.api.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(this.userService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(this.userService.getById(id));
    }


    @PostMapping
    public ResponseEntity<User> create(@RequestBody UserDto userDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
            this.userService.createUser(
                userDto.getEmail(), userDto.getFirstName(), userDto.getLastName(), userDto.getUsername(), userDto.getPhone()));
    }


    @PutMapping("/{id}")
    public ResponseEntity<User> putUser(@PathVariable("id") Integer id, @RequestBody UserDto userDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(
            this.userService.updateUser( id,
                userDto.getEmail(), userDto.getFirstName(), userDto.getLastName(), userDto.getUsername(), userDto.getPhone()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<User> deleteUser(@PathVariable("id") Integer id){
        return ResponseEntity.ok(this.userService.deleteUser(id));
    }

}
