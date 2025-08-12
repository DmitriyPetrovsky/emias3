package ru.formatc.emiasapp.model.polices;

import lombok.Data;

@Data
public class PoliceDto extends Police {
    private String policeName;
    private String permissionType;

    @Override
    public String toString() {
        String omsNumber = super.getOmsNumber();
        String dateOfBirth = super.getBirthDate();
        return "Название полиса: " + policeName + "\nНомер полиса: " + omsNumber + "\nДата рождения: " + dateOfBirth;
    }

}
