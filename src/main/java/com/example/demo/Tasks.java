package com.example.demo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Tasks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "tasks_id")
    private Long taskId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users users;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Roles roles;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "scheduled_at", nullable = false , columnDefinition = "DATE")
    private LocalDate scheduledAt;

    @Column(name = "reminder_time")
    private String reminderTime;

    @Column(name = "created_at" , nullable = false , updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Tasks.Status status = Tasks.Status.PENDING;

    public  enum Status {
        PENDING,SENT,CANCELLED
    }

}











