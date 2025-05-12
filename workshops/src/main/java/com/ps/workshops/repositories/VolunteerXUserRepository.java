package com.ps.workshops.repositories;

import com.ps.workshops.entities.VolunteerXUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface VolunteerXUserRepository extends JpaRepository<VolunteerXUser, Long> {
    VolunteerXUser findByUserIdAndVolunteerId(Long userId, Long volunteerId);
    List<VolunteerXUser> findByUserId(Long userId);
    List<VolunteerXUser> findByVolunteerId(Long volunteerId);
}
