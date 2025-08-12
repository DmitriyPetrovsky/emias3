package ru.formatc.emiasapp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import ru.formatc.emiasapp.model.polices.PoliceDto;
import ru.formatc.emiasapp.model.polices.PoliceMapper;
import ru.formatc.emiasapp.model.polices.PolicyResponse;


import java.util.List;
import java.util.Objects;
import java.util.Scanner;

@Slf4j
@Service
public class PolicesInfo {
    private final PoliceMapper mapper;
    private final DataTransferService transferService;

    public PolicesInfo(PoliceMapper mapper, DataTransferService transferService) {
        this.mapper = mapper;
        this.transferService = transferService;
    }

    public List<PoliceDto> getPoliciesList() {
        transferService.updateTokens();
        String url = "https://emias.info/api-eip/v1/policy/list";
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<String> requestEntity = new HttpEntity<>(headers);
        log.info("Отправляю запрос с токеном {}", transferService.getEiToken());
        try {
            ResponseEntity<PolicyResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    PolicyResponse.class
            );
            List<PoliceDto> policesList = mapper.getPoliceDto(Objects.requireNonNull(response.getBody()));
            return policesList;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
