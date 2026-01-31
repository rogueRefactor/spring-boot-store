package com.project.store.controller;

import com.project.store.dtos.RegisterUserRequest;
import com.project.store.dtos.UserDto;
import com.project.store.entities.User;
import com.project.store.utils.Mapper;
import com.project.store.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;


    @GetMapping
    public Iterable<UserDto> getAllUsers(){
        return userRepository.findAll().stream().map(Mapper::mapUserToDTO).toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
        var user = userRepository.findById(id).orElse(null);
        if(user == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(
            @RequestBody RegisterUserRequest request){
        var user = userRepository.save(Mapper.mapRegisterUserRequestToUser(request));
        return new ResponseEntity<>(Mapper.mapUserToDTO(user), HttpStatus.CREATED);
    }
}
