package ru.formatc.emiasapp.model.specialists;

import lombok.Data;
import java.util.List;

@Data
public class ServiceResponse {
    private List<Service> payload;

    @Data
    public static class Service {
        private String code;
        private String title;
        private String parentCode;
        private String parentTitle;
        private List<Speciality> specialities;
    }

    @Data
    public static class Speciality {
        private String specialityCode;
        private String specialityName;
        private Boolean isMultipleLpuSpeciality;
        private Boolean ignoreAttachment;
        private List<Certificate> certificates;
    }

    @Data
    public static class Certificate {
        private String name;
        private Boolean isPaidCertificate;
    }
}