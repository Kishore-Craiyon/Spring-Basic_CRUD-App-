package com.example.crudapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudapp.modal.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
