package com.example.demo;

import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<@NonNull Tasks,@NonNull Long> {
    List<Tasks>findAllByOrderByTaskIdAsc();
    List<Tasks>findByScheduledAtAndStatus(LocalDate scheduledAt , Tasks.Status status);
}
