package ru.formatc.emiasapp.model.polices;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PoliceForRecord extends Police {
    private final List<String> specialityId;
    private final List<String> lpuTypeId;

    public PoliceForRecord(Police police, String specialityId) {
        super(police.getOmsNumber(), police.getBirthDate());
        this.specialityId = List.of(specialityId);
        lpuTypeId = new ArrayList<>();
    }
}
