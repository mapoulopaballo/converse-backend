package com.example.demo;

import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<@NonNull Roles , @NonNull Long> {
    List<Roles>findAllByOrderByRoleIdAsc();

}
