package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

import java.util.List;

@Data
public class Payload {
    private List<DoctorsInfo> doctorsInfo;
    private List<NotAvailableDoctor> notAvailableDoctors;
}
