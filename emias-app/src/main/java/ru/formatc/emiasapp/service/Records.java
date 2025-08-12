package ru.formatc.emiasapp.service;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.formatc.emiasapp.model.polices.Police;
import ru.formatc.emiasapp.model.records.AppointmentResponse;
import ru.formatc.emiasapp.model.records.RecordDto;
import ru.formatc.emiasapp.model.records.RecordMapper;


import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class Records {
    private final RestTemplate restTemplate;
    private final RecordMapper mapper;
    private final DataTransferService transferService;

    public Records(RestTemplate restTemplate, RecordMapper mapper, DataTransferService transferService) {
        this.restTemplate = restTemplate;
        this.mapper = mapper;
        this.transferService = transferService;
    }

    public List<RecordDto> getRecords() {
        Police police = transferService.getPolice();
        List<RecordDto> records = new ArrayList<>();
        String url = "https://emias.info/api-eip/v8/saOrchestrator/getAppointmentReceptionsByPatient";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());

        HttpEntity<Police> requestEntity = new HttpEntity<>(police, headers);
        log.info("Отправляю запрос с токеном {}", transferService.getEiToken());
        try {
            ResponseEntity<AppointmentResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    AppointmentResponse.class
            );
            records = mapper.getRecords(response.getBody());
        } catch (Exception e) {
            log.error("Ошибка при запросе: {}", e.getMessage(), e);
        }
        return records;
    }
}
