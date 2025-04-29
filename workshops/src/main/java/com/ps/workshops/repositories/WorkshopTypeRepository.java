package com.ps.workshops.repositories;

import com.ps.workshops.entities.WorkshopType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopTypeRepository extends JpaRepository<WorkshopType, Long> {
    WorkshopType findByType(String type);
}
