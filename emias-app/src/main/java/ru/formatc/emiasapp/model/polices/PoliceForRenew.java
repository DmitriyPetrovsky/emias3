package ru.formatc.emiasapp.model.polices;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PoliceForRenew extends Police {
    String appointmentId;
    List<String> lpuTypeId;

    public PoliceForRenew(Police police, String appointmentId) {
        super(police.getOmsNumber(), police.getBirthDate());
        this.appointmentId = appointmentId;
        lpuTypeId = new ArrayList<>();
    }
}
