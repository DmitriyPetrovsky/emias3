package ru.formatc.emiasapp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.formatc.emiasapp.model.polices.Police;
import ru.formatc.emiasapp.model.records.AppointmentResponse;
import ru.formatc.emiasapp.model.records.RecordDto;
import ru.formatc.emiasapp.model.referral.ReferralDto;
import ru.formatc.emiasapp.model.referral.ReferralModel;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReferralService {
    private final DataTransferService transferService;
    private final RestTemplate restTemplate;

    public List<ReferralDto> getReferrals() {
        Police police = transferService.getPolice();
        List<ReferralDto> referrals = new ArrayList<>();
        String url = "https://emias.info/api-eip/v2/saOrchestrator/getAssignmentsReferralsInfo";
        transferService.updateTokens();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());

        HttpEntity<Police> requestEntity = new HttpEntity<>(police, headers);
        log.info("Отправляю запрос с токеном {}", transferService.getEiToken());
        try {
            ResponseEntity<ReferralModel> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    ReferralModel.class
            );
            referrals = mapper.getRecords(response.getBody());
        } catch (Exception e) {
            log.error("Ошибка при запросе: {}", e.getMessage(), e);
        }
        return referrals;
    }
}
