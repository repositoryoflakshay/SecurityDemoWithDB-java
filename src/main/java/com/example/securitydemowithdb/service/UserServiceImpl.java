package com.example.securitydemowithdb.service;

import com.example.securitydemowithdb.entity.User;
import com.example.securitydemowithdb.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User save(User user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(1);

        return  userRepository.save(user);
    }

}
