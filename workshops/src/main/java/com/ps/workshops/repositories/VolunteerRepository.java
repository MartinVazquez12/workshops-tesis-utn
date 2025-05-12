package com.ps.workshops.repositories;

import com.ps.workshops.entities.Volunteer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VolunteerRepository extends JpaRepository<Volunteer, Long> {
    Boolean existsByWorkshopId(Long workshopId);
    List<Volunteer> findByWorkshopId(Long workshopId);
}
