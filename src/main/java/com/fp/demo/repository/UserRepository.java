package com.fp.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fp.demo.domain.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
