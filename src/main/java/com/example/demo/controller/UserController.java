package com.example.demo.controller;

import com.example.demo.model.AppUser;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/appUsers")
@RequiredArgsConstructor
public class UserController {
    private final UserService  userService;
    private final UserRepository userRepository;

    @PostMapping("/create")
    public ResponseEntity<AppUser> createUser (@RequestBody AppUser user) {

      return  ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppUser> getUserByID (@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<AppUser> updateUser (@PathVariable Long id, @RequestBody AppUser user) {
        AppUser appUser= userService.updateUser(id, user);
        return ResponseEntity.ok(appUser);
    }


    @DeleteMapping("/delete/{id}")
    public  ResponseEntity<Void> deleteUser(@PathVariable Long id) {

        userService.deleteUserById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/allusers")
    public ResponseEntity<List<AppUser>> getAllUsers() {
        userService.getAllUsers();
        return ResponseEntity.ok(userRepository.findAll());
    }


}
