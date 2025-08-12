package ru.formatc.emiasapp.model.newRecord;

import lombok.Data;

@Data
public class SpecialityDto {
    private String specialityName;
    private String code;

    @Override
    public String toString() {
        return specialityName;
    }
}
