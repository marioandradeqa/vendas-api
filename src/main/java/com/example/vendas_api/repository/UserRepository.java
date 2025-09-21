package com.example.vendas_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.vendas_api.model.User;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    User findByEmail(String email);
}



