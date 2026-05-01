package com.example.SecurityDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloController {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    private DummyRepo repo;
@GetMapping("/hello")
    public  String hello(){
    return "Hello World";
}
@GetMapping("/get")
public List<User> getUsers(){
    return repo.findAll();
}
@PostMapping("/add")
public void addUser(@RequestBody User user){
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    System.out.println("Adding User");
    repo.save(user);
}
}
