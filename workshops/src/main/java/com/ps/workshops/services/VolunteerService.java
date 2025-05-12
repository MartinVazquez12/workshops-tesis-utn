package com.ps.workshops.services;

import com.ps.workshops.dtos.VolunteerDtos.GetVolunteerDto;
import com.ps.workshops.dtos.VolunteerDtos.GetVxUDto;
import com.ps.workshops.dtos.VolunteerDtos.PostVolunteerDto;
import com.ps.workshops.dtos.VolunteerDtos.PostVxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Volunteer;
import com.ps.workshops.entities.Workshop;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VolunteerService {
    GetVolunteerDto createVolunteer(PostVolunteerDto volunteer);
    List<GetVolunteerDto> getVolunteers(Long id, Long workshopId, Long userId);
    List<GetVxUDto> getUsersOfVolunteer(Long volunteerId);
    PostVxUDto postVolunteerXUser(PostVxUDto vxu);
    GetVolunteerDto updateVolunteerState(Long id, String state);
    PostVxUDto updateVxuState(Long id, String state);

}
