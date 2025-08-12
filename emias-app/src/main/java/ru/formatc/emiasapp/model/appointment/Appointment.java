package ru.formatc.emiasapp.model.appointment;

import lombok.Data;
import ru.formatc.emiasapp.model.DoctorDto;

import java.time.LocalDateTime;

@Data
public class Appointment {
    private long id;
    private boolean isTmk;
    private String number;
    private long lpuId;
    private String typeLpu;
    private String nameLpu;
    private String lpuAddress;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String type;
    private boolean enableCancel;
    private boolean enableShift;
    private long availableResourceId;
    private long complexResourceId;
    private long roomId;
    private String roomNumber;
    private long addressPointId;
    private DoctorDto toDoctor;
    private int statusId;


}