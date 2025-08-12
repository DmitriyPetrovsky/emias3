package ru.formatc.emiasapp.model.polices;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PoliceForSpec extends Police {
    String isChatBotEnabled;

    public PoliceForSpec(Police police) {
        super(police.getOmsNumber(), police.getBirthDate());
        isChatBotEnabled = "false";

    }
}
