package ru.formatc.emiasapp.model.records;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecordDto {
    long appointmentId;
    String specialityName;
    String doctorFio;
    String ldpTypeName;
    String startTime;
    String address;

    @Override
    public String toString() {
        String result = "";
        if (ldpTypeName != null) {
            result = "Запись: " + ldpTypeName + "\nВремя приёма: "
                    + startTime + "\nАдрес: " + address;
        } else if (doctorFio != null) {
            result = "Специальность: " + specialityName + "\nВрач: " + doctorFio + "\nВремя приёма: "
                    + startTime + "\nАдрес: " + address;
        }
        return result;
    }
}
