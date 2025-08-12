package ru.formatc.emiasapp.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ru.formatc.emiasapp.model.CreateAppointmentDto;
import ru.formatc.emiasapp.model.doctorsInfo.Doctor;
import ru.formatc.emiasapp.model.doctorsInfo.DoctorMapper;
import ru.formatc.emiasapp.model.doctorsInfo.DoctorResponse;
import ru.formatc.emiasapp.model.inquiryPurpose.InquiryPurposeDto;
import ru.formatc.emiasapp.model.inquiryPurpose.InquiryPurposeResponse;
import ru.formatc.emiasapp.model.newRecord.SpecialityDto;
import ru.formatc.emiasapp.model.newRecord.SpecialityMapper;
import ru.formatc.emiasapp.model.polices.Police;
import ru.formatc.emiasapp.model.polices.PoliceForGetShedule;
import ru.formatc.emiasapp.model.polices.PoliceForRecord;
import ru.formatc.emiasapp.model.polices.PoliceForSpec;
import ru.formatc.emiasapp.model.record.AppointmentResponse;
import ru.formatc.emiasapp.model.shedule.AvailableResourceResponse;
import ru.formatc.emiasapp.model.specialists.ServiceResponse;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewRecord {
    private final RestTemplate restTemplate;
    private final SpecialityMapper mapper;
    private final DoctorMapper doctorMapper;
    private final DataTransferService transferService;

    // Получаем перечень специальностей
    public List<SpecialityDto> getSpecialities() {
        PoliceForSpec police = new PoliceForSpec(transferService.getPolice());
        List<SpecialityDto> specialities = new ArrayList<>();
        String url = "https://emias.info/api-eip/v6/saOrchestrator/getSpecialitiesInfo";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<PoliceForSpec> requestEntity = new HttpEntity<>(police, headers);
        try {
            ResponseEntity<ServiceResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    ServiceResponse.class
            );
            specialities = mapper.getSpDto(response.getBody());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return specialities;
    }

    // Получаем список доступных докторов
    public <T extends Police> List<Doctor> getDoctorsList(T policeRequest) {
        String url = "https://emias.info/api-eip/v4/saOrchestrator/getDoctorsInfo";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<T> requestEntity = new HttpEntity<>(policeRequest, headers);
        try {
            ResponseEntity<DoctorResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    DoctorResponse.class
            );
            return doctorMapper.mapToDoctors(response.getBody());
        } catch (Exception e) {
            System.out.println("Error while fetching doctors list: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    // Получаем список доступных и недоступных докторов
    public List<Doctor> getAllDoctorsList(String specialityId) {
        PoliceForRecord police = new PoliceForRecord(transferService.getPolice(), specialityId);
        String url = "https://emias.info/api-eip/v4/saOrchestrator/getDoctorsInfo";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<PoliceForRecord> requestEntity = new HttpEntity<>(police, headers);
        try {
            ResponseEntity<DoctorResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    DoctorResponse.class
            );
            return doctorMapper.mapToAllDoctors(response.getBody());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    // Получаем доступное время для записи
    public AvailableResourceResponse getDoctorsFreeTime(String eiToken, Police pol, Doctor doctor) {
        PoliceForGetShedule police = new PoliceForGetShedule(pol, doctor);
        if (transferService.isShifting()) {
            police.setAppointmentId(transferService.getAppointmentId());
        }
        String url = "https://emias.info/api-eip/v3/saOrchestrator/getAvailableResourceScheduleInfo";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", eiToken);
        HttpEntity<PoliceForGetShedule> requestEntity = new HttpEntity<>(police, headers);
        try {
            ResponseEntity<AvailableResourceResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    AvailableResourceResponse.class
            );
            System.out.println(response.getBody());
            return response.getBody();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    // Получаем поводы для записи
    public InquiryPurposeDto getInquiryPurpose() {
        String url = String.format("https://emias.info/api-eip/v6/inquiryPurpose/getInquiryPurpose?omsNumber=%s&birthDate=%s&isMainPage=false&lpuTypeId=70&specialityCode=%s",
                transferService.getPolice().getOmsNumber(),
                transferService.getPolice().getBirthDate(),
                transferService.getSpecialityCode());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
        try {
            ResponseEntity<InquiryPurposeResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    InquiryPurposeResponse.class
            );
            System.out.println(response.getBody());
            return inquiryPurposeMapper(response.getBody());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    // Запись
    public ResponseEntity<AppointmentResponse> recording(CreateAppointmentDto caDto) {
        String url = "https://emias.info/api-eip/v3/saOrchestrator/createAppointment";
        if (transferService.isShifting()) {
            url = "https://emias.info/api-eip/v3/saOrchestrator/shiftAppointment";
        }
        if (transferService.getPermissionType().equals("CHILD")){
            caDto.setInquiryPurposeId(null);
        }
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<CreateAppointmentDto> requestEntity = new HttpEntity<>(caDto, headers);
        try {
            ResponseEntity<AppointmentResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    AppointmentResponse.class
            );
            System.out.println(response.getBody());
            return response;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void cancel(PoliceForGetShedule police) {
        String url = "https://emias.info/api-eip/v4/saOrchestrator/cancelAppointment";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("ei-token", transferService.getEiToken());
        HttpEntity<PoliceForGetShedule> requestEntity = new HttpEntity<>(police, headers);
        try {
            ResponseEntity<Object> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    Object.class
            );
            System.out.println(response.getBody());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private InquiryPurposeDto inquiryPurposeMapper(InquiryPurposeResponse response) {
        if (response.getPayload() == null || response.getPayload().isEmpty()) {
            throw new RuntimeException("No purposes found in response");
        }

        InquiryPurposeResponse.PayloadItem item = response.getPayload().stream()
                .filter(p -> p.getCode().equals("252"))
                .findFirst()
                .orElse(response.getPayload().get(1));  // Берём первый элемент, если не нашли 252

        InquiryPurposeDto dto = new InquiryPurposeDto();
        dto.setInquiryPurposeId(item.getInquiryPurposeId());
        dto.setInquiryPurposeCode(item.getInquiryPurposeCode());
        return dto;
    }
}



