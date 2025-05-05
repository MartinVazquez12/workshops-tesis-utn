package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.WorkshopDtos.AvailabilityDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopAvailability;
import com.ps.workshops.entities.WorkshopXUser;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.repositories.WorkshopXUserRepository;
import com.ps.workshops.services.WorkshopXUserService;
import org.modelmapper.ModelMapper;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WorkshopXUserServiceImpl implements WorkshopXUserService {

    private final WorkshopXUserRepository workshopXUserRepository;
    private final WorkshopRepository workshopRepository;
    private final ModelMapper modelMapper;
    private final RestTemplate restTemplate;

    public WorkshopXUserServiceImpl(WorkshopXUserRepository workshopXUserRepository, WorkshopRepository workshopRepository, ModelMapper modelMapper, RestTemplate restTemplate) {
        this.workshopXUserRepository = workshopXUserRepository;
        this.workshopRepository = workshopRepository;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
    }

    @Override
    public PostWxUDto createWorkshopXUser(PostWxUDto workshopXUser) {
        if(workshopXUserRepository.existsByWorkshopIdAndUserId(workshopXUser.getWorkshopId(), workshopXUser.getUserId())) {
            throw new IllegalArgumentException("El usuario ya existe en ese taller");
        }

        WorkshopXUser workshopXUser1 = new WorkshopXUser();
        workshopXUser1.setUserId(workshopXUser.getUserId());
        workshopXUser1.setWorkshopId(workshopXUser.getWorkshopId());
        workshopXUser1.setEnrollmentDate(LocalDate.now());
        workshopXUser1.setExpirationDate(LocalDate.now().plusDays(30));

        workshopXUserRepository.save(workshopXUser1);
        Optional<Workshop> workshop = workshopRepository.findById(workshopXUser.getWorkshopId());
        if(workshop.isEmpty()) {
            return null;
        }
        workshop.get().setEnrolledCount(workshop.get().getEnrolledCount() + 1);
        workshopRepository.save(workshop.get());

        return workshopXUser;
    }

    @Override
    public List<GetWorkshopDto> getAllWorkshopsXUser(Long userId) {
        List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findByUserId(userId);
        if(workshopXUsers.isEmpty()) {
            throw new IllegalArgumentException("El usuario no tiene talleres");
        }
        List<GetWorkshopDto> workshopXUserDtos = new ArrayList<>();
        for(WorkshopXUser workshopXUser : workshopXUsers) {
            Workshop workshop = workshopRepository.findById(workshopXUser.getWorkshopId()).orElse(null);
            if(workshop == null) {
                return null;
            }
            GetWorkshopDto getWorkshopDto = new GetWorkshopDto();
            getWorkshopDto.setId(workshop.getId());
            getWorkshopDto.setName(workshop.getName());
            getWorkshopDto.setDescription(workshop.getDescription());
            getWorkshopDto.setMaxCapacity(workshop.getMaxCapacity());
            getWorkshopDto.setEnrolledCount(workshop.getEnrolledCount());
            getWorkshopDto.setStartDate(workshop.getStartDate());
            getWorkshopDto.setEndDate(workshop.getEndDate());
            getWorkshopDto.setStatus(workshop.getStatus());
            getWorkshopDto.setCreatedByEmployeeId(workshop.getCreatedByEmployeeId());
            getWorkshopDto.setLogo(workshop.getLogo());
            getWorkshopDto.setCreatedAt(workshop.getCreatedAt());
            getWorkshopDto.setDeactivatedAt(workshop.getDeactivatedAt());
            getWorkshopDto.setCvuCbu(workshop.getCvuCbu());
            getWorkshopDto.setWorkshopType(workshop.getWorkshopType().getType());
            getWorkshopDto.setAvailabilities(new ArrayList<>());
            for(WorkshopAvailability availability : workshop.getAvailabilities()) {
                AvailabilityDto availabilityDto = new AvailabilityDto();
                availabilityDto.setDayOfWeek(availability.getDayOfWeek());
                availabilityDto.setStartTime(availability.getStartTime());
                availabilityDto.setEndTime(availability.getEndTime());
                getWorkshopDto.getAvailabilities().add(availabilityDto);
            }
            workshopXUserDtos.add(getWorkshopDto);
        }

        return workshopXUserDtos;
    }

    @Override
    public List<UserDto> getAllUsersXWorkshop(Long workshopId) {
        List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findByWorkshopId(workshopId);
        if(workshopXUsers.isEmpty()) {
            throw new IllegalArgumentException("El usuario no tiene talleres");
        }
        List<UserDto> userDtos = new ArrayList<>();
        String url = "http://localhost:8081/user/get";
        ResponseEntity<List<UserDto>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<UserDto>>() {}
        );

        List<UserDto> usersAPI = response.getBody();

        for(WorkshopXUser workshopXUser : workshopXUsers) {
            for(UserDto userDto : usersAPI) {
                if(userDto.getId().equals(workshopXUser.getUserId())) {
                    userDtos.add(userDto);
                }
            }
        }


        return userDtos;
    }

    @Override
    public void deleteWorkshopXUser(Long userId) {
        List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findByUserId(userId);
        if (workshopXUsers.isEmpty()) {
            throw new IllegalArgumentException("El usuario no tiene talleres");
        }
        workshopXUserRepository.deleteAll(workshopXUsers);
        for(WorkshopXUser workshopXUser : workshopXUsers) {
            Workshop workshop = workshopRepository.findById(workshopXUser.getWorkshopId()).orElse(null);
            if(workshop == null) {
                throw new IllegalArgumentException("Error");
            }
            workshop.setEnrolledCount(workshop.getEnrolledCount() - 1);
            workshopRepository.save(workshop);
        }
    }
}
