package ru.formatc.emiasapp.model;


import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class UserToSend {
    private String omsNumber = "3292789769000141";
    private String birthDate = "2012-07-30";
    private Integer specialityId;
    private String referralId = "172744947481";
    private Integer appointmentId;
    private Integer lpuId;
}
