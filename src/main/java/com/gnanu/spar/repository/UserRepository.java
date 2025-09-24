package com.gnanu.spar.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gnanu.spar.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}