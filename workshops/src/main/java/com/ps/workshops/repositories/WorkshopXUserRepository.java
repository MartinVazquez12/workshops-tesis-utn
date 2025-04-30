package com.ps.workshops.repositories;

import com.ps.workshops.entities.WorkshopXUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkshopXUserRepository extends JpaRepository<WorkshopXUser, Long> {
    Boolean existsByWorkshopIdAndUserId(Long workshopId, Long userId);
}
