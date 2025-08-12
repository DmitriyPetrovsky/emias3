package ru.formatc.emiasapp.model.newRecord;

import lombok.Data;

import java.util.List;

@Data
public class SpecialitiesResponse {
    private List<PayloadItem> payload;
}

@Data
class PayloadItem {
    private String code;
    private String title;
    private String parentCode;
    private String parentTitle;
    private List<Speciality> specialities;
}

@Data
class Speciality {
    private String specialityCode;
    private String specialityName;
    private Boolean isMultipleLpuSpeciality;
    private Boolean ignoreAttachment;
    private List<Certificate> certificates;
}

@Data
class Certificate {
    private String name;
    private Boolean isPaidCertificate;
}