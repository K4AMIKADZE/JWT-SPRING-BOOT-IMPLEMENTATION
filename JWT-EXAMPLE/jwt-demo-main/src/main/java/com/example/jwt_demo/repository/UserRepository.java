package com.example.jwt_demo.repository;

import com.example.jwt_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByGmail(String gmail);
    boolean existsByGmail(String gmail);

    List<User> findUsersByGmail(String gmail);
    
}