package ru.formatc.emiasapp.model.polices;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Police {
    private String omsNumber;
    private String birthDate;
}
