package com.ps.workshops.services;

import com.ps.workshops.dtos.NoticesDtos.EmailBodyDto;

import java.util.List;

public interface EmailService {
    EmailBodyDto updateEmailBody(EmailBodyDto emailBodyDto);
    List<EmailBodyDto> getAllEmails(String type);
}
