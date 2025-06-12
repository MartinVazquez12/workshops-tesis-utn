package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.WorkshopDtos.AvailabilityDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWxUDto;
import com.ps.workshops.dtos.WxUDtos.GiveRolDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.entities.WorkshopAvailability;
import com.ps.workshops.entities.WorkshopXUser;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.repositories.WorkshopXUserRepository;
import com.ps.workshops.services.PictureService;
import com.ps.workshops.services.WorkshopXUserService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


@Service
public class WorkshopXUserServiceImpl implements WorkshopXUserService {

    private final WorkshopXUserRepository workshopXUserRepository;
    private final WorkshopRepository workshopRepository;
    private final PictureService pictureService;
    private final RestTemplate restTemplate;

    public WorkshopXUserServiceImpl(WorkshopXUserRepository workshopXUserRepository, WorkshopRepository workshopRepository, PictureService pictureService, RestTemplate restTemplate) {
        this.workshopXUserRepository = workshopXUserRepository;
        this.workshopRepository = workshopRepository;
        this.pictureService = pictureService;
        this.restTemplate = restTemplate;
    }

    @Override
    public GetWxUDto createWorkshopXUser(PostWxUDto workshopXUser) {
        WorkshopXUser workshopXUserJp = workshopXUserRepository.findByWorkshopIdAndUserId(workshopXUser.getWorkshopId(), workshopXUser.getUserId());
        if(workshopXUserJp != null) {
            if(workshopXUserJp.getStatus().equals("ACTIVO")){
                throw new IllegalArgumentException("Usuario ya suscripto");
            }
        }


        WorkshopXUser workshopXUser1 = new WorkshopXUser();
        if(workshopXUserJp != null) {
            if(workshopXUserJp.getStatus().equals("PENDIENTE")){
                workshopXUser1.setId(workshopXUserJp.getId());
            }
        }
        workshopXUser1.setUserId(workshopXUser.getUserId());
        workshopXUser1.setWorkshopId(workshopXUser.getWorkshopId());
        workshopXUser1.setStatus("PENDIENTE");

        WorkshopXUser workshopXUser2 = workshopXUserRepository.save(workshopXUser1);


        GetWxUDto getWxUDto = new GetWxUDto();
        getWxUDto.setWorkshopId(workshopXUser2.getWorkshopId());
        getWxUDto.setUserId(workshopXUser2.getUserId());
        getWxUDto.setId(workshopXUser2.getId());

        return getWxUDto;
    }

    //TODO SE PODRIAN TRAER LOS FINALIZADOS PARA MOSTRARLOS EN SU LISTA
    @Override
    public List<GetWorkshopDto> getAllWorkshopsXUser(Long userId) {
        List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findByUserIdAndStatus(userId, "ACTIVO");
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

            List<String> pictureUUIDs = pictureService.getUUIDsByWorkshopId(workshop.getId().intValue());
            if (!pictureUUIDs.isEmpty()) {
                getWorkshopDto.setLogo(pictureUUIDs.get(0));
            } else {
                // Opcional: setear un valor por defecto o dejarlo null
                getWorkshopDto.setLogo(null);
            }

            getWorkshopDto.setCreatedAt(workshop.getCreatedAt());
            getWorkshopDto.setDeactivatedAt(workshop.getDeactivatedAt());
            getWorkshopDto.setPrice(workshop.getPrice());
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
        List<WorkshopXUser> workshopXUsers = workshopXUserRepository.findByWorkshopIdAndStatus(workshopId, "ACTIVO");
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

    @Override
    public void premiumWorkshopXUser(Long wxuId) {
        WorkshopXUser workshopXUser = this.workshopXUserRepository.findById(wxuId).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "aaaaaaaaaaaaaaaa"));

        // ✅ Ya está activo, no hacer nada
        if ("ACTIVO".equalsIgnoreCase(workshopXUser.getStatus())) {
            System.out.println("El usuario ya está activo en este taller, omitiendo duplicado.");
            return;
        }

        workshopXUser.setStatus("ACTIVO");
        workshopXUser.setEnrollmentDate(LocalDate.now());
        workshopXUser.setExpirationDate(LocalDate.now().plusDays(30));
        workshopXUserRepository.save(workshopXUser);

        Optional<Workshop> workshop = workshopRepository.findById(workshopXUser.getWorkshopId());
        if(workshop.isEmpty()) {
            throw new IllegalArgumentException("El usuario no tiene talleres");
        }
        workshop.get().setEnrolledCount(workshop.get().getEnrolledCount() + 1);
        workshopRepository.save(workshop.get());

        List<Long> rolesToGive = Collections.singletonList(5L); //Suscriptor
        String USERS_SERVICE_URL = "http://localhost:8081/role/give";
        //headers para el post
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<List<Long>> requestEntity = new HttpEntity<>(rolesToGive, headers);

        // Realizamos la llamada al endpoint
        ResponseEntity<GiveRolDto> response = restTemplate.exchange(
                USERS_SERVICE_URL + "?userId=" + workshopXUser.getUserId(),
                HttpMethod.POST,
                requestEntity,
                GiveRolDto.class
        );

        if (response.getStatusCode() == HttpStatus.OK) {
            System.out.println("Rol asignado: " + response.getBody());
        } else {
            System.out.println("Error al asignar el rol.");
        }

    }

    @Scheduled(cron = "0 0 0 * * *") // todos los días a las 00:00
    @Transactional
    public void updateExpiredWorkshops() {
        List<WorkshopXUser> expiredWorkshops = workshopXUserRepository
                .findByExpirationDateBeforeAndStatusNot(LocalDate.now(), "FINALIZADO");

        for (WorkshopXUser wu : expiredWorkshops) {
            wu.setStatus("FINALIZADO");
        }

        workshopXUserRepository.saveAll(expiredWorkshops);
    }

}
