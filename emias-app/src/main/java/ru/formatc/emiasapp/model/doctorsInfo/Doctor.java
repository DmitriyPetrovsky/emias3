package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
public class Doctor {
    private String fullName;
    private LocalDateTime time;
    private String address;
    private long addressId;
    private long availableResourceId;
    private long complexResourceId;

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