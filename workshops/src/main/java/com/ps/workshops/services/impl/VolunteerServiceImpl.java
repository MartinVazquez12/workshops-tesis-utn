package com.ps.workshops.services.impl;

import com.ps.workshops.entities.Volunteer;
import com.ps.workshops.services.VolunteerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VolunteerServiceImpl implements VolunteerService {

    @Override
    public Volunteer createVolunteer(Volunteer volunteer) {
        return null;
    }

    @Override
    public List<Volunteer> getVolunteersByWorkshop(Long workshopId) {
        return List.of();
    }

    @Override
    public Volunteer getVolunteerById(Long id) {
        return null;
    }
}
