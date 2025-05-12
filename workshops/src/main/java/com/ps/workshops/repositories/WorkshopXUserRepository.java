package com.ps.workshops.repositories;

import com.ps.workshops.entities.WorkshopXUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface WorkshopXUserRepository extends JpaRepository<WorkshopXUser, Long> {
    List<WorkshopXUser> findByUserId(Long userId);
    List<WorkshopXUser> findByUserIdAndStatus(Long userId, String status);
    List<WorkshopXUser> findByWorkshopIdAndStatus(Long workshopId, String status);
    WorkshopXUser findByWorkshopIdAndUserId(Long workshopId, Long userId);
    List<WorkshopXUser> findByExpirationDateBeforeAndStatusNot(LocalDate date, String status);
}
