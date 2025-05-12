package com.ps.workshops.controllers;

import com.ps.workshops.dtos.VolunteerDtos.GetVolunteerDto;
import com.ps.workshops.dtos.VolunteerDtos.GetVxUDto;
import com.ps.workshops.dtos.VolunteerDtos.PostVolunteerDto;
import com.ps.workshops.dtos.VolunteerDtos.PostVxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Volunteer;
import com.ps.workshops.services.VolunteerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/volunteer")
@CrossOrigin
public class VolunteerController {

    private final VolunteerService volunteerService;

    public VolunteerController(VolunteerService volunteerService) {
        this.volunteerService = volunteerService;
    }

    @PostMapping("/post")
    public ResponseEntity<GetVolunteerDto> postVolunteer(@RequestBody PostVolunteerDto volunteer) {
        GetVolunteerDto getVol = volunteerService.createVolunteer(volunteer);
        if(getVol == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(getVol);
    }

    @GetMapping("/get")
    public ResponseEntity<List<GetVolunteerDto>> getVolunteers(@RequestParam(required = false) Long volunteerId,
                                                               @RequestParam(required = false) Long workshopId,
                                                               @RequestParam(required = false) Long userId) {
        List<GetVolunteerDto> volunteers = volunteerService.getVolunteers(volunteerId, workshopId, userId);
        if(volunteers == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(volunteers);
    }

    @GetMapping("get-uxv")
    public ResponseEntity<List<GetVxUDto>> getUsersofVolunteer(@RequestParam Long volunteerId) {
        List<GetVxUDto> users = volunteerService.getUsersOfVolunteer(volunteerId);
        if(users == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(users);
    }


    @PostMapping("/post-vxu")
    public ResponseEntity<PostVxUDto> postVxU(@RequestBody PostVxUDto vxU) {
        PostVxUDto postVxUDto = volunteerService.postVolunteerXUser(vxU);
        if(postVxUDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(postVxUDto);
    }

    @PutMapping("/put")
    public ResponseEntity<GetVolunteerDto> putVolunteer(@RequestParam Long volunteerId, @RequestParam String state) {
        GetVolunteerDto putVol = volunteerService.updateVolunteerState(volunteerId, state);
        if(putVol == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(putVol);
    }

    @PutMapping("/put-vxu")
    public ResponseEntity<PostVxUDto> putVolunteerXUser(@RequestParam Long vxuId, @RequestParam String state) {
        PostVxUDto putVxu = volunteerService.updateVxuState(vxuId, state);
        if(putVxu == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(putVxu);
    }


}
