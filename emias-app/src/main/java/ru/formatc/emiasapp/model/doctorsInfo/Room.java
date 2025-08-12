package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

@Data
public class Room {
    private Long id;
    private String number;
    private Long lpuId;
    private String lpuShortName;
    private Long addressPointId;
    private String defaultAddress;
    private String availabilityDate;
}
