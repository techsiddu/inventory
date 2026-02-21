package com.school.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.inventory.user.User;
import com.school.inventory.user.UserRepository;
import java.util.Optional;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    UserRepository userRepository;

    @GetMapping("/{email}")
    public ResponseEntity<User> getUser(@PathVariable String email){
        
        Optional<User> user = userRepository.findByEmail(email);

        if(user.isPresent()){
            System.out.println("user details:"+user.get().toString());
            return ResponseEntity.ok(user.get());
        }
        return ResponseEntity.notFound().build();
    }


}
