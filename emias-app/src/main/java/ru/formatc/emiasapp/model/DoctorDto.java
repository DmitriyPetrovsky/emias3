package ru.formatc.emiasapp.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
public class DoctorDto {
    private String fullName;
    private LocalDateTime time;
    private String address;
    private long addressId;

    @Override
    public String toString() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formattedDate = time.format(formatter);
        String result = "К доктору " + fullName + "\n"
                + "Ближайшая запись доступна на : " + formattedDate + "\n"
                + "По адресу: " + address;
        return result;
    }
}