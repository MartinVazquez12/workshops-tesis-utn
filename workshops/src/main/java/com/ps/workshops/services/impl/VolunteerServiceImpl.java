package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.VolunteerDtos.GetVolunteerDto;
import com.ps.workshops.dtos.VolunteerDtos.GetVxUDto;
import com.ps.workshops.dtos.VolunteerDtos.PostVolunteerDto;
import com.ps.workshops.dtos.VolunteerDtos.PostVxUDto;
import com.ps.workshops.dtos.WxUDtos.GiveRolDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Volunteer;
import com.ps.workshops.entities.VolunteerXUser;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopXUser;
import com.ps.workshops.repositories.VolunteerRepository;
import com.ps.workshops.repositories.VolunteerXUserRepository;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.services.VolunteerService;
import org.modelmapper.ModelMapper;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class VolunteerServiceImpl implements VolunteerService {

    private final VolunteerRepository volunteerRepository;
    private final VolunteerXUserRepository volunteerXUserRepository;
    private final WorkshopRepository workshopRepository;
    private final ModelMapper modelMapper;
    private final RestTemplate restTemplate;

    public VolunteerServiceImpl(VolunteerRepository volunteerRepository, VolunteerXUserRepository volunteerXUserRepository, WorkshopRepository workshopRepository, ModelMapper modelMapper, RestTemplate restTemplate) {
        this.volunteerRepository = volunteerRepository;
        this.volunteerXUserRepository = volunteerXUserRepository;
        this.workshopRepository = workshopRepository;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
    }

    @Override
    public GetVolunteerDto createVolunteer(PostVolunteerDto volunteer) {
        if(volunteerRepository.existsByWorkshopId(volunteer.getWorkshopId())) {
            throw new IllegalArgumentException("Volunteer already exists for the workshop");
        }

        Optional<Workshop> workshop = workshopRepository.findById(volunteer.getWorkshopId());
        if(workshop.isEmpty()){
            throw new IllegalArgumentException("Workshop not found");
        }

        Volunteer vol = new Volunteer();
        vol.setDescription(volunteer.getDescription());
        vol.setCreatedAt(LocalDateTime.now());
        vol.setStatus("Creado");
        vol.setDeactivatedAt(null);
        vol.setWorkshop(workshop.get());
        Volunteer volunteerSaved = volunteerRepository.save(vol);

        return modelMapper.map(volunteerSaved, GetVolunteerDto.class);
    }

    @Override
    public List<GetVolunteerDto> getVolunteers(Long id, Long workshopId, Long userId) {
        List<GetVolunteerDto> volunteerDtos = new ArrayList<>();
        if(id == null && workshopId == null && userId == null) {
            List<Volunteer> volunteers = volunteerRepository.findAll();
            for(Volunteer volunteer : volunteers){
                GetVolunteerDto vol = modelMapper.map(volunteer, GetVolunteerDto.class);
                volunteerDtos.add(vol);
            }
        }
        if(id != null) {
            //VOLUNTARIADO POR ID PARA MOSTRAR
            Optional<Volunteer> volunteer = volunteerRepository.findById(id);
            if(volunteer.isEmpty()){
                throw new IllegalArgumentException("Volunteer with id not found");
            }
            GetVolunteerDto vol = modelMapper.map(volunteer.get(), GetVolunteerDto.class);
            volunteerDtos.add(vol);
        }
        else if(workshopId != null) {
            //VOLUNTARIADO DEL TALLER
            List<Volunteer> volunteers = volunteerRepository.findByWorkshopId(workshopId);
            if(volunteers.isEmpty()){
                throw new IllegalArgumentException("Volunteers workshopId not found");
            }
            for(Volunteer volunteer : volunteers){
                GetVolunteerDto vol = modelMapper.map(volunteer, GetVolunteerDto.class);
                volunteerDtos.add(vol);
            }
        }
        else {
            //VOLUNTARIADOS DEL USUARIO
            List<VolunteerXUser> volunteerXUser = volunteerXUserRepository.findByUserId(userId);
            for(VolunteerXUser vxu : volunteerXUser){
                Optional<Volunteer> vol = volunteerRepository.findById(vxu.getVolunteerId());
                if(vol.isEmpty()){
                    throw new IllegalArgumentException("Volunteer with id not found");
                }
                GetVolunteerDto getVol = modelMapper.map(vol.get(), GetVolunteerDto.class);
                volunteerDtos.add(getVol);
            }
        }

        return volunteerDtos;
    }

    @Override
    public List<GetVxUDto> getUsersOfVolunteer(Long volunteerId) {
        List<VolunteerXUser> volunteerXUsers = volunteerXUserRepository.findByVolunteerId(volunteerId);
        if(volunteerXUsers.isEmpty()){
            throw new IllegalArgumentException("no hay un voluntariado con el id " + volunteerId);
        }

        String url = "http://localhost:8081/user/get";
        ResponseEntity<List<UserDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<UserDto>>() {}
        );

        List<UserDto> usersAPI = response.getBody();

        List<GetVxUDto> getVxUDtos = new ArrayList<>();
        for(VolunteerXUser vxu : volunteerXUsers) {
            for(UserDto userDto : usersAPI) {
                if(userDto.getId().equals(vxu.getUserId())) {
                    GetVxUDto getVxUDto = modelMapper.map(userDto, GetVxUDto.class);
                    getVxUDto.setPostulation(vxu.getPostulation());
                    getVxUDto.setStatus(vxu.getStatus());
                    getVxUDto.setVxuId(vxu.getId());
                    getVxUDtos.add(getVxUDto);
                }
            }
        }

        return getVxUDtos;
    }

    @Override
    public PostVxUDto postVolunteerXUser(PostVxUDto vxu) {
        VolunteerXUser volunteerXUser = volunteerXUserRepository.findByUserIdAndVolunteerId(vxu.getUserId(), vxu.getVolunteerId());
        if(volunteerXUser != null){
            if(!volunteerXUser.getStatus().equals("Finalizado")) {
                throw new IllegalArgumentException("Voluntariado existe y todavia no finalizo");
            }
        }

        VolunteerXUser newVolunteerXUser = new VolunteerXUser();
        newVolunteerXUser.setUserId(vxu.getUserId());
        newVolunteerXUser.setVolunteerId(vxu.getVolunteerId());
        newVolunteerXUser.setJoinedDate(LocalDate.now());
        newVolunteerXUser.setStatus("Pendiente");
        newVolunteerXUser.setPostulation(vxu.getPostulation());
        VolunteerXUser vxuSaved = volunteerXUserRepository.save(newVolunteerXUser);
        vxu.setId(vxuSaved.getId());


        List<Long> rolesToGive = Collections.singletonList(4L); //Voluntariado
        String USERS_SERVICE_URL = "http://localhost:8081/role/give";
        //headers para el post
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<List<Long>> requestEntity = new HttpEntity<>(rolesToGive, headers);

        // Realizamos la llamada al endpoint
        ResponseEntity<GiveRolDto> response = restTemplate.exchange(
                USERS_SERVICE_URL + "?userId=" + vxu.getUserId(),
                HttpMethod.POST,
                requestEntity,
                GiveRolDto.class
        );

        if (response.getStatusCode() == HttpStatus.OK) {
            System.out.println("Rol asignado: " + response.getBody());
        } else {
            System.out.println("Error al asignar el rol.");
        }


        return vxu;
    }

    @Override
    public GetVolunteerDto updateVolunteerState(Long id, String state) {
        Optional<Volunteer> volunteer = volunteerRepository.findById(id);
        if(volunteer.isEmpty()){
            throw new IllegalArgumentException("Volunteer with id not found");
        }
        volunteer.get().setStatus(state);
        volunteerRepository.save(volunteer.get());

        return modelMapper.map(volunteer.get(), GetVolunteerDto.class);
    }

    @Override
    public PostVxUDto updateVxuState(Long id, String state) {
        Optional<VolunteerXUser> vxu = volunteerXUserRepository.findById(id);
        if(vxu.isEmpty()){
            throw new IllegalArgumentException("Volunteer with id not found");
        }
        vxu.get().setStatus(state);
        volunteerXUserRepository.save(vxu.get());
        return modelMapper.map(vxu.get(), PostVxUDto.class);
    }
}
