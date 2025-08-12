package ru.formatc.emiasapp.model.record;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
public class AppointmentResponse {
    @Data
    public static class Payload {
        private long appointmentId;
        private String appointmentNumber;
    }

    private Payload payload;
}
