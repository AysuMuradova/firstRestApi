package com.example.demo.service;

import com.example.demo.model.AppUser;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AppUser createUser (AppUser user) {
      return  userRepository.save(user);
    }
    public AppUser getUserById (Long id) {
        return  userRepository.findById(id).get();
    }
    public AppUser updateUser (Long id, AppUser user) {
        AppUser existUser = userRepository.findById(id).get();
        existUser.setUsername(user.getUsername());
        existUser.setPassword(user.getPassword());
        return userRepository.save(existUser);
    }

    public void deleteUserById (Long id) {
        userRepository.deleteById(id);
    }

    public List<AppUser> getAllUsers() {
       return userRepository.findAll();
    }

}
