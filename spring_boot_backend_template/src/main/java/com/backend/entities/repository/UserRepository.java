package com.backend.entities.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
