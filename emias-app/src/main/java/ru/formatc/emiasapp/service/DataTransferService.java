package ru.formatc.emiasapp.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import ru.formatc.emiasapp.model.TokenEntity;
import ru.formatc.emiasapp.model.doctorsInfo.Doctor;
import ru.formatc.emiasapp.model.polices.Police;
import ru.formatc.emiasapp.model.records.RecordDto;
import ru.formatc.emiasapp.repository.TokenRepository;


import java.time.LocalDateTime;
import java.util.List;

@Service
@Getter
@Setter
@RequiredArgsConstructor
public class DataTransferService {
    private final TokenRepository tokenRepository;
    private Police police;
    private String permissionType;
    private String eiToken;
    private String refreshToken;
    private List<Doctor> doctorList;
    private Doctor doctor;
    private LocalDateTime selectedTime;
    private String specialityCode;
    private String policeHolderName;
    private boolean isShifting = false;
    private long appointmentId;
    private RecordDto recordDto;


    @Override
    public String getEiToken() {
        return eiToken;
    }

    public void updateTokens() {
        TokenEntity token = tokenRepository.findTopByOrderByIdDesc();
        eiToken = token.getEitoken();
        refreshToken = token.getRefreshtoken();
    }

}
