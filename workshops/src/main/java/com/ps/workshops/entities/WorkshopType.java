package com.ps.workshops.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "workshop_types")
@Data
public class WorkshopType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String type;

}

