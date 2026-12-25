package org.learning.ecommercemicroservice.service;


import org.learning.ecommercemicroservice.model.User;
import org.learning.ecommercemicroservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> addUser(User user){
        userRepository.save(user);
        return userRepository.findAll();
    }

    public List<User> fetchAllUser(){return userRepository.findAll();}

    public Optional<User> fetchUserById(Long id){return userRepository.findById(id);}

    public boolean updateUser(Long id , User updatedUser){
        return userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    userRepository.save(existingUser);
                    return true;
                })
                .orElse(false);
    }
}
