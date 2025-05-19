package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "workshops")
@Data
@EqualsAndHashCode(exclude = {"picture"})
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column(length = 600)
    private String description;

    @Column
    private Integer maxCapacity; // Cupo maximo

    @Column
    private Integer enrolledCount; // Inscriptos

    @Column
    private LocalDate startDate;

    @Column
    private LocalDate endDate;

    @Column
    private Boolean status; // active / inactive

    @Column
    private Long createdByEmployeeId;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime deactivatedAt;

    @Column
    private Double price;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workshop_type_id", nullable = false)
    private WorkshopType workshopType;

    @OneToMany(mappedBy = "workshop", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Volunteer> volunteers;

    @OneToMany(mappedBy = "workshop", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<WorkshopAvailability> availabilities = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "picture_id")
    private Picture picture;

}

