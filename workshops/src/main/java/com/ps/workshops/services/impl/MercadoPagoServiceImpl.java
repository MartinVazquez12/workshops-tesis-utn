package com.ps.workshops.services.impl;

import com.mercadopago.client.merchantorder.MerchantOrderClient;
import com.mercadopago.client.preference.PreferenceBackUrlsRequest;
import com.mercadopago.client.preference.PreferenceClient;
import com.mercadopago.client.preference.PreferenceItemRequest;
import com.mercadopago.client.preference.PreferenceRequest;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;
import com.mercadopago.resources.merchantorder.MerchantOrder;
import com.mercadopago.resources.merchantorder.MerchantOrderPayment;
import com.mercadopago.resources.preference.Preference;
import com.mercadopago.resources.preference.PreferenceBackUrls;
import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWxUDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.entities.Workshop;
import com.ps.workshops.repositories.WorkshopRepository;
import com.ps.workshops.repositories.WorkshopXUserRepository;
import com.ps.workshops.services.MercadoPagoService;
import com.ps.workshops.services.WorkshopXUserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.hibernate.jdbc.Work;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MercadoPagoServiceImpl implements MercadoPagoService {

    private final WorkshopXUserRepository workshopXUserRepository;
    private final WorkshopRepository workshopRepository;
    private final WorkshopXUserService workshopXUserService;
    private final PreferenceClient preferenceClient;
    private final MerchantOrderClient merchantOrderClient;
    private static final String CURRENCY = "ARS";

    @Value("${back.url}")
    private String BACK_URL;

    @Override
    public Preference createPreference(PostWxUDto postWxUDto) throws MPException, MPApiException {

        GetWxUDto getWxUDto = workshopXUserService.createWorkshopXUser(postWxUDto);
        Optional<Workshop> workshop = workshopRepository.findById(getWxUDto.getWorkshopId());
        if (workshop.isEmpty()) {
            throw new EntityNotFoundException("Workshop not found");
        }

        PreferenceItemRequest preferenceItemRequest = PreferenceItemRequest.builder()
                .title(workshop.get().getName())
                .description("Compra de taller")
                .quantity(1)
                .unitPrice(BigDecimal.valueOf(workshop.get().getPrice()))
                .currencyId(CURRENCY)
                .build();

        //TODO URL MODIFICAR
        PreferenceBackUrlsRequest preferenceBackUrlsRequest = PreferenceBackUrlsRequest.builder()
                .success("https://b4b1-190-11-137-58.ngrok-free.app/workshops") //TODO CAMBIAR POR MIS URL EN HTTPS
                .pending("https://b4b1-190-11-137-58.ngrok-free.app/workshops") //TODO CAMBIAR POR MIS URL EN HTTPS
                .failure("https://b4b1-190-11-137-58.ngrok-free.app/workshops") //TODO CAMBIAR POR MIS URL EN HTTPS
                .build();

        String notificationUrl = BACK_URL + "mp/" + getWxUDto.getId();

        PreferenceRequest preferenceRequest = PreferenceRequest.builder()
                .items(List.of(preferenceItemRequest))
                .backUrls(preferenceBackUrlsRequest)
                .notificationUrl(notificationUrl)
                .autoReturn("approved")
                .build();


        return preferenceClient.create(preferenceRequest);
    }

    @Override
    public String receiveNotification(String topic, String resource, Long wxuId) throws MPException, MPApiException {

        if ("merchant_order".equalsIgnoreCase(topic) && resource != null) {
            String[] resourceParts = resource.split("/");
            Long merchantOrderId = Long.valueOf(resourceParts[resourceParts.length - 1]);
            MerchantOrder merchantOrder = this.merchantOrderClient.get(merchantOrderId);

            if ("paid".equalsIgnoreCase(merchantOrder.getOrderStatus())) {
                workshopXUserService.premiumWorkshopXUser(wxuId);
            }
        }

        return "Notification Recibida";
    }
}
