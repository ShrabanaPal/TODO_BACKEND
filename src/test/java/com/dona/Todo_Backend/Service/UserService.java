package com.dona.Todo_Backend.Service;


import com.dona.Todo_Backend.model.User;
import com.dona.Todo_Backend.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public User register(User user){
        return repo.save(user);
    }

    public  Optional<User> login(String email , String password){
        return Optional.ofNullable(repo.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new RuntimeException("Invalid Credential")));
    }

}
