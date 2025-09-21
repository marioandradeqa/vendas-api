package com.example.vendas_api.users;

import com.example.vendas_api.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID; // Import UUID

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers() {
        log.info("Getting all users");
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable UUID id) {
        log.info("Getting user by id: {}", id);
        return userService.getUserById(id)
                .map(user -> {
                    log.info("User found: {}", user);
                    return ResponseEntity.ok(user);
                })
                .orElseGet(() -> {
                    log.warn("User with id {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable UUID id, @RequestBody UserUpdateRequest userRequest) {
        log.info("Updating user with id {}: {}", id, userRequest.email());
        User updatedUser = userService.updateUser(id, userRequest);
        if (updatedUser != null) {
            log.info("User updated: {}", updatedUser);
            return ResponseEntity.ok(updatedUser);
        } else {
            log.warn("User with id {} not found for update", id);
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        log.info("Deleting user with id: {}", id);
        userService.deleteUser(id);
        log.info("User with id {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    // New record for User update requests
    public record UserUpdateRequest(String email, String password) {}
}
