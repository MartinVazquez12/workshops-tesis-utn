package com.ps.workshops.repositories;

import com.ps.workshops.entities.Workshop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
    List<Workshop> getWorkshopByStatusOrderByEnrolledCountDesc(Boolean status);
}
