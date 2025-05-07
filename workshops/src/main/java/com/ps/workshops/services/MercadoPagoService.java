package com.ps.workshops.services;

import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;
import com.mercadopago.resources.preference.Preference;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WorkshopDtos.PostWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import org.springframework.stereotype.Service;

@Service
public interface MercadoPagoService {
    Preference createPreference(PostWxUDto postWxUDto) throws MPException, MPApiException;
    String receiveNotification(String topic, String resource, Long wxuId) throws MPException, MPApiException;
}
