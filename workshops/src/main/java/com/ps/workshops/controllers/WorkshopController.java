package com.ps.workshops.controllers;

import com.ps.workshops.dtos.WorkshopDtos.*;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.services.WorkshopService;
import com.ps.workshops.services.WorkshopXUserService;
import org.apache.catalina.User;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/workshop")
@CrossOrigin
public class WorkshopController {
    private final WorkshopService workshopService;
    private final WorkshopXUserService workshopXUserService;


    public WorkshopController(WorkshopService workshopService, WorkshopXUserService workshopXUserService) {
        this.workshopService = workshopService;
        this.workshopXUserService = workshopXUserService;
    }

    @PostMapping(value = "/post", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<GetWorkshopDto> postWorkshop(
            @RequestPart("workshop") PostWorkshopDto workshop,
            @RequestPart("logo") MultipartFile logo
    ) throws IOException {

        return ResponseEntity.ok(workshopService.createWorkshop(workshop, logo));
    }

    @GetMapping("/get")
    public ResponseEntity<List<GetWorkshopDto>> getWorkshops(@RequestParam(required = false) Long idWorkshop) {
        List<GetWorkshopDto> workshops = workshopService.getWorkshops(idWorkshop);
        if(workshops == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(workshops);
    }

    @PutMapping("/update")
    public ResponseEntity<GetWorkshopDto> updateWorkshop(@RequestBody UpdateWorkshopDto workshop) {
        GetWorkshopDto workshopDto = workshopService.updateWorkshop(workshop);
        if(workshopDto == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(workshopDto);
    }

    @PutMapping("/update-state")
    public ResponseEntity<GetWorkshopDto> updateWorkshopState(@RequestBody UpdateStateWorkshopDto workshop) {
        GetWorkshopDto getWorkshopDto = workshopService.updateStatus(workshop);
        if(getWorkshopDto == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(getWorkshopDto);
    }


    @PostMapping("/type/post")
    public ResponseEntity<TypeDto> postWorkshopType(@RequestBody TypeDto type) {
        TypeDto typeDto = workshopService.createWorkshopType(type);
        if(typeDto == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(typeDto);
    }

    @GetMapping("/type/get")
    public ResponseEntity<List<TypeDto>> getWorkshopType(@RequestParam(required = false) Long id) {
        List<TypeDto> types = workshopService.getWorkshopTypes(id);
        if(types == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(types);
    }

    @PostMapping("/wxu/post")
    public ResponseEntity<GetWxUDto> postUserInWorkshop(@RequestBody PostWxUDto wxu) {
        GetWxUDto wxUDto = workshopXUserService.createWorkshopXUser(wxu);
        if(wxUDto == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(wxUDto);
    }

    @GetMapping("/wxu/get-wxu")
    public ResponseEntity<List<GetWorkshopDto>> getWorkshopsXUser(@RequestParam(required = true) Long idUser) {
        List<GetWorkshopDto> workshops = workshopXUserService.getAllWorkshopsXUser(idUser);
        if(workshops == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(workshops);
    }

    @GetMapping("/wxu/get-uxw")
    public ResponseEntity<List<UserDto>> getUsersXWorkshop(@RequestParam(required = true) Long idWorkshop) {
        List<UserDto> users = workshopXUserService.getAllUsersXWorkshop(idWorkshop);
        if(users == null) {
            return ResponseEntity.badRequest().body(null);
        }
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/wxu/delete")
    public ResponseEntity<Workshop> deleteWxU(@RequestParam Long id) {
        workshopXUserService.deleteWorkshopXUser(id);
        return ResponseEntity.ok(null);
    }


}
