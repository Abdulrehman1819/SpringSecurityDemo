package com.example.SecurityDemo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Repository;

@Repository
public interface DummyRepo extends JpaRepository<User,Integer> {
     User findUserByName(String name);
}
