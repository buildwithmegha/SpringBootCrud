package com.example.ServiceA.controller;

import com.example.ServiceA.dto.UserRequestDTO;
import com.example.ServiceA.dto.UserResponseDTO;
import com.example.ServiceA.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

//    @GetMapping
//    public ResponseEntity<List<UserResponseDTO>> getAllUsers(){
//        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
//    }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers(page, size));
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO userRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(userRequestDTO));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getAllUsers(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsersById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
