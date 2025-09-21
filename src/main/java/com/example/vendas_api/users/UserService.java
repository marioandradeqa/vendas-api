package com.example.vendas_api.users;

import com.example.vendas_api.model.User;
import com.example.vendas_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID; // Import UUID

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(UUID id) {
        return userRepository.findById(id);
    }

    public User updateUser(UUID id, UserController.UserUpdateRequest userRequest) { // Change parameter type
        return userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setEmail(userRequest.email());
                    if (userRequest.password() != null && !userRequest.password().isEmpty()) {
                        existingUser.setPassword(passwordEncoder.encode(userRequest.password()));
                    }
                    return userRepository.save(existingUser);
                })
                .orElse(null);
    }

    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}
