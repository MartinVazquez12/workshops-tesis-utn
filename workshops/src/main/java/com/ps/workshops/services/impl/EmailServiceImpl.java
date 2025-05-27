package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.NoticesDtos.EmailBodyDto;
import com.ps.workshops.entities.EmailBody;
import com.ps.workshops.repositories.EmailBodyRepository;
import com.ps.workshops.services.EmailService;
import jakarta.persistence.EntityNotFoundException;
import lombok.Data;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmailServiceImpl implements EmailService {

    private final EmailBodyRepository emailBodyRepository;
    private final ModelMapper modelMapper;

    public EmailServiceImpl(EmailBodyRepository emailBodyRepository, ModelMapper modelMapper) {
        this.emailBodyRepository = emailBodyRepository;
        this.modelMapper = modelMapper;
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
