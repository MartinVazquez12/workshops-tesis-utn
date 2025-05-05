package com.ps.workshops.repositories;

import com.ps.workshops.entities.WorkshopXUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkshopXUserRepository extends JpaRepository<WorkshopXUser, Long> {
    Boolean existsByWorkshopIdAndUserId(Long workshopId, Long userId);
    List<WorkshopXUser> findByWorkshopId(Long workshopId);
    List<WorkshopXUser> findByUserId(Long userId);
}
