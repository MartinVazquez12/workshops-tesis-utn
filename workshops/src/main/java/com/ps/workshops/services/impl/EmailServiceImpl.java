package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.NoticesDtos.EmailBodyDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.EmailBody;
import com.ps.workshops.entities.TokenEmail;
import com.ps.workshops.repositories.EmailBodyRepository;
import com.ps.workshops.repositories.TokenEmailRepository;
import com.ps.workshops.services.EmailService;
import jakarta.persistence.EntityNotFoundException;

import org.modelmapper.ModelMapper;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class EmailServiceImpl implements EmailService {

    private final EmailBodyRepository emailBodyRepository;
    private final TokenEmailRepository tokenEmailRepository;
    private final ModelMapper modelMapper;
    private final RestTemplate restTemplate;

    public EmailServiceImpl(EmailBodyRepository emailBodyRepository, ModelMapper modelMapper, RestTemplate restTemplate, TokenEmailRepository tokenEmailRepository) {
        this.emailBodyRepository = emailBodyRepository;
        this.modelMapper = modelMapper;
        this.restTemplate = restTemplate;
        this.tokenEmailRepository = tokenEmailRepository;
    }

    @Override
    public EmailBodyDto updateEmailBody(EmailBodyDto emailBodyDto) {
        if(!emailBodyRepository.existsByType(emailBodyDto.getType())) {
            throw new EntityNotFoundException("Email Body not found");
        }
        EmailBody emailBody = modelMapper.map(emailBodyDto, EmailBody.class);
        EmailBody emailSaved = emailBodyRepository.save(emailBody);

        return modelMapper.map(emailSaved, EmailBodyDto.class);
    }

    @Override
    public List<EmailBodyDto> getAllEmails(String type) {
        List<EmailBodyDto> emailsToReturn = new ArrayList<>();
        List<EmailBody> emailsGet = new ArrayList<>();

        if(type == null){
            emailsGet = emailBodyRepository.findAll();
        }
        else {
            EmailBody emailBody = emailBodyRepository.findByType(type);
            emailsGet.add(emailBody);
        }

        for(EmailBody emailBody : emailsGet) {
            emailsToReturn.add(modelMapper.map(emailBody, EmailBodyDto.class));
        }

        return emailsToReturn;
    }

}
