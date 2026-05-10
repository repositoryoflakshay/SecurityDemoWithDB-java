package com.example.securitydemowithdb.controller;

import com.example.securitydemowithdb.entity.Register;
import com.example.securitydemowithdb.entity.User;
import com.example.securitydemowithdb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/users")
    public String save(@RequestBody Register register){
        User user = new User();
        user.setUsername(register.getUsername());
        user.setPassword(register.getPassword());
        userService.save(user);
        return "User registered successfully";

    }
}
