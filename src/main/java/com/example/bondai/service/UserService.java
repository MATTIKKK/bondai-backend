package com.example.bondai.service;

import com.example.bondai.model.User;
import com.example.bondai.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public void register(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public Optional<User> login(String login, String password){
        Optional<User> user = userRepository.findByLogin(login);


        if(user.isPresent() && encoder.matches(password, user.get().getPassword())){
            return user;
        }

        return Optional.empty();
    }
}
