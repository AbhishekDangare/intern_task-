package com.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.entities.User;
import com.backend.entities.repository.UserRepository;

//import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.web.bind.annotation.RequestBody;
@RestController 
@RequestMapping("/user")
@CrossOrigin(origins="*")


public class UserController {
    @Autowired
    private UserRepository repo;
    
   @PostMapping("/save")
   public User saveData(@RequestBody User user) {
	   System.out.println(user.getName());
       System.out.println(user.getNumber());
       System.out.println(user.getEmail());
	   return repo.save(user);
   }
  
}
