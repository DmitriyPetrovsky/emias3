package ru.formatc.emiasapp.model.doctorsInfo;

import lombok.Data;

import java.util.List;

@Data
public class DoctorsInfo {
    private Long lpuId;
    private String lpuShortName;
    private String defaultAddress;
    private List<AvailableResource> availableResources;
}
