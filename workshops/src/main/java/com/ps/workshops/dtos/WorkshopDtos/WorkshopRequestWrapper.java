package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class WorkshopRequestWrapper {
    private PostWorkshopDto workshop;
    private MultipartFile logo;

    // Getters y setters
}
