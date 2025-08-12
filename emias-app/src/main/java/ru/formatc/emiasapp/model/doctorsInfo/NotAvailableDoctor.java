package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

import java.util.List;

@Data
public class NotAvailableDoctor {
    private Long id;
    private Boolean isTmk;
    private Long lpuId;
    private String name;
    private Integer arType;
    private Boolean specialityChangeAbility;
    private Long arSpecialityId;
    private String arSpecialityName;
    private MainDoctor mainDoctor;
    private List<ReceptionType> receptionType;
    private List<ComplexResource> complexResource;
    private Boolean district;
    private Boolean replacement;
    private Boolean nondistrict;
    private Boolean availableByReferral;
}
