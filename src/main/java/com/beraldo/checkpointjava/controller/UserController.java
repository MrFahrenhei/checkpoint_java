package com.beraldo.checkpointjava.controller;

import com.beraldo.checkpointjava.dto.UserRequest;
import com.beraldo.checkpointjava.dto.UserResponse;
import com.beraldo.checkpointjava.exception.NotFoundException;
import com.beraldo.checkpointjava.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.module.ResolutionException;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    //CRUD methods

    @Autowired
    private UserService userService;

    //C create
    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody @Valid UserRequest request){
        try{
            userService.createUser(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("User Created");
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //R read (one)
    @GetMapping()
    public ResponseEntity<List<UserResponse>> showAllUsers(){
        List<UserResponse> userResponses = userService.getAllUsers();
        return ResponseEntity.ok(userResponses);
    }

    //R read (all)
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> showUser(@PathVariable("id") Long userId){
        UserResponse userResponse = userService.getUser(userId);
        return ResponseEntity.ok(userResponse);
    }

    //U update
    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable("id") Long userId, @RequestBody @Valid UserRequest request){
        try {
            userService.updateUser(userId, request);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("User updated");
        }catch (NotFoundException|IllegalArgumentException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //D delete (sort of)
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<String> deactivateUser(@PathVariable("id") Long userId){
        userService.deactivateUser(userId);
        return ResponseEntity.noContent().build();
    }

    // undelete (sort of)
    @PatchMapping("/{id}/activate")
    public ResponseEntity<String> activateUser(@PathVariable("id") Long userId){
        userService.activateUser(userId);
        return ResponseEntity.ok().build();
    }
}
