package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

@Data
public class ComplexResource {
    private Long id;
    private String name;
    private Room room;
}
