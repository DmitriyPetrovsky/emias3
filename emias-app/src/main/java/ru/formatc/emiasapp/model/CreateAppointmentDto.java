package ru.formatc.emiasapp.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAppointmentDto {
    private String omsNumber;
    private String birthDate;
    private long availableResourceId;
    private long complexResourceId;
    private String startTime;
    private String endTime;
    private Integer inquiryPurposeCode;
    private Integer inquiryPurposeId;
    private Long appointmentId;
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private Integer receptionTypeId;

    @Override
    public String toString() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        return "CreateAppointmentDto{" +
                "omsNumber='" + omsNumber + '\'' +
                ", birthday='" + birthDate + '\'' +
                ", availableResourceId=" + availableResourceId +
                ", complexResourceId=" + complexResourceId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", receptionTypeId=" + receptionTypeId +
                ", inquiryPurposeCode=" + inquiryPurposeCode +
                ", inquiryPurposeId=" + inquiryPurposeId +
                ", appointmentId=" + appointmentId +
                '}';
    }
}
