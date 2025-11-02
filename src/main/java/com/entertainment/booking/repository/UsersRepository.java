package com.entertainment.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.entertainment.booking.model.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
    Users findByEmailAndPassword(String email, String password);
    Users findByEmail(String email);
}
