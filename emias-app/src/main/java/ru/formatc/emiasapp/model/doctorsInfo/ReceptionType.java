package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

@Data
public class ReceptionType {
    private Integer code;
    private String name;
    private String primary;
    private String home;
}
