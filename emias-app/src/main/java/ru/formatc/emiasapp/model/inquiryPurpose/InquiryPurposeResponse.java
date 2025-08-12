package ru.formatc.emiasapp.model.inquiryPurpose;

import lombok.Data;

import java.util.List;


@Data
    public class InquiryPurposeResponse {

        private List<PayloadItem> payload;

        @Data
        public static class PayloadItem {
            private String code;
            private String title;
            private String shortName;
            private String description;
            private InquiryPurposeCategory inquiryPurposeCategory;
            private List<GroupMedicalSpeciality> groupMedicalSpeciality;
            private Integer inquiryPurposeCode;
            private Integer inquiryPurposeId;
            private List<Integer> lpuTypeId;
            private List<Purpose> purpose;
        }

        @Data
        public static class InquiryPurposeCategory {
            private Integer id;
            private String title;
        }

        @Data
        public static class GroupMedicalSpeciality {
            private String code;
            private String title;
            private String description;
            private List<Speciality> specialities;
        }

        @Data
        public static class Speciality {
            private String code;
            private String name;
            private Boolean isMultipleLpuSpeciality;
        }

        @Data
        public static class Purpose {
            private String purposeName;
            private Integer inquiryPurposeCode;
            private Integer inquiryPurposeId;
            private InquiryPurposeCategory inquiryPurposeCategory;
            private List<GroupMedicalSpeciality> groupMedicalSpeciality;
            private List<Integer> lpuTypeId;
        }
    }
