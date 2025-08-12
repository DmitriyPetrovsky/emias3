package ru.formatc.emiasapp.model.polices;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import lombok.EqualsAndHashCode;
import ru.formatc.emiasapp.model.doctorsInfo.Doctor;

@EqualsAndHashCode(callSuper = true)
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PoliceForGetShedule extends Police {
    private Long availableResourceId;
    private Long complexResourceId;
    private Long appointmentId;

    public PoliceForGetShedule(Police police, Doctor doctor) {
        super(police.getOmsNumber(), police.getBirthDate());
        this.availableResourceId = doctor.getAvailableResourceId();
        this.complexResourceId = doctor.getComplexResourceId();
    }

    public PoliceForGetShedule(Police police, long appointmentId) {
        super(police.getOmsNumber(), police.getBirthDate());
        this.appointmentId = appointmentId;
    }
}
