package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

@Data
public class MainDoctor {
    private String specialityName;
    private Long specialityId;
    private String firstName;
    private String lastName;
    private String secondName;
    private Long mejiId;
    private Long employeeId;
}
