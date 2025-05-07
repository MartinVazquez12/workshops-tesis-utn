package com.ps.workshops.controllers;

import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;
import com.mercadopago.resources.preference.Preference;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.services.MercadoPagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/mp")
@CrossOrigin
@RequiredArgsConstructor
public class MercadoPagoController {

    private final MercadoPagoService mercadoPagoService;

    @PostMapping
    public ResponseEntity<Preference> createPreference(@RequestBody PostWxUDto wxUDto) throws MPException, MPApiException {
        return ResponseEntity.ok(mercadoPagoService.createPreference(wxUDto));
    }

    @PostMapping("/{wxuId}")
    public ResponseEntity<String> receiveNotification(@RequestBody Map<String, Object> body, @PathVariable Long wxuId) throws MPException, MPApiException {
        String topic = (String) body.get("topic");
        String resource = (String) body.get("resource");
        return ResponseEntity.ok(mercadoPagoService.receiveNotification(topic, resource, wxuId));
    }

}
