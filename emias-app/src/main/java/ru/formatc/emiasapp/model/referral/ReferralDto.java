package ru.formatc.emiasapp.model.referral;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReferralDto {
    long referralId;
    String ldpTypeName;
    String specialityName;
    LocalDate startTime;
    LocalDate endTime;

}
