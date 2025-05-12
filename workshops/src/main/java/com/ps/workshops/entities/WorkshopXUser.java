package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "workshop_users")
@Data
public class WorkshopXUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Long userId;

    @Column
    private Long workshopId;

    @Column
    private LocalDate enrollmentDate;

    @Column
    private LocalDate expirationDate;

    @Column
    private String status; // enrolled / canceled / finished
}
