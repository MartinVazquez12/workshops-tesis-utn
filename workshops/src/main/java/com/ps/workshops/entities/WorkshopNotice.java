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

    @Column
    private String title;

    @Column(length = 600)
    private String message;

    @Column
    private String rol;

    @Column
    private boolean active;

    @Column
    private String image;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime deactivatedAt;

    @OneToOne
    @JoinColumn(name = "picture_id")
    private Picture picture;
}
