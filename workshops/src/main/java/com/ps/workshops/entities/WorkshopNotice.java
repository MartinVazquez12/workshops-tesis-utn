package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "workshop_notices")
@Data
public class WorkshopNotice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "workshop_id", nullable = false)
    private Workshop workshop;

    private String message;

    private boolean active;

    private String image;

    private LocalDateTime createdAt;
    private LocalDateTime deactivatedAt;
}
