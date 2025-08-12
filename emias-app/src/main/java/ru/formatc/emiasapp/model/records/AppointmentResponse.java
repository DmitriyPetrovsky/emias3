package ru.formatc.emiasapp.model.records;

import lombok.Data;

import java.util.List;

import lombok.Data;
import java.util.List;

@Data
public class AppointmentResponse {
    private Payload payload;

    @Data
    public static class Payload {
        private List<Appointment> appointment;
    }

    @Data
    public static class Appointment {
        private Long id;
        private String number;
        private Long lpuId;
        private String typeLpu;
        private String nameLpu;
        private String lpuAddress;
        private String startTime;
        private String endTime;
        private String type;
        private Boolean enableCancel;
        private Boolean enableShift;
        private Long availableResourceId;
        private Long complexResourceId;
        private Long roomId;
        private String roomNumber;
        private Long addressPointId;
        private ToLdp toLdp;
        private Integer statusId;
        private Referral referral;
        private Boolean isTmk;
        private ToDoctor toDoctor;

        @Data
        public static class ToLdp {
            private Long ldpTypeId;
            private String ldpTypeName;
        }

        @Data
        public static class Referral {
            private Long referralId;
            private String startTime;
            private String endTime;
            private Long lpuId;
        }

        @Data
        public static class ToDoctor {
            private Integer specialityId;
            private String specialityName;
            private String doctorFio;
            private Integer receptionTypeId;
        }
    }
}