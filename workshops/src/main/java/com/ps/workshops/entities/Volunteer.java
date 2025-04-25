package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "volunteers")
@Data
public class Volunteer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workshop_id", nullable = false)
    private Workshop workshop;

    @Column
    private String description;
    @Column
    private LocalDate joinedDate;
    @Column
    private String status; // pending / accepted / rejected
    @Column
    private LocalDateTime createdAt;
    @Column
    private LocalDateTime deactivatedAt;
}

