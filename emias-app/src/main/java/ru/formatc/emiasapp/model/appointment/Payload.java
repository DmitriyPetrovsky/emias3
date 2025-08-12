package ru.formatc.emiasapp.model.appointment;

import lombok.Data;

import java.util.List;

@Data
public class Payload {
    private List<Appointment> appointment;
}
