package com.ps.workshops.services;

import com.ps.workshops.entities.Volunteer;
import com.ps.workshops.entities.Workshop;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VolunteerService {
    //TODO CREAR DTOS
    Volunteer createVolunteer(Volunteer volunteer);
    List<Volunteer> getVolunteersByWorkshop(Long workshopId);
    Volunteer getVolunteerById(Long id);
}
