package com.example.demo;

import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
    public interface UserRepository extends JpaRepository<@NonNull Users,@NonNull Long> {
        List<Users> findAllByOrderByUserIdAsc();
        boolean existsByEmail(String email);
        Users findByEmail(String email);
    }
