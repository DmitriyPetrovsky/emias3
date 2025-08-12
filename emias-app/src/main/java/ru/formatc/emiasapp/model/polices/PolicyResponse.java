package ru.formatc.emiasapp.model.polices;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class PolicyResponse {
    private Payload payload;
}

@Getter @Setter
class Payload {
    private boolean policySyncByEIM;
    private boolean policySyncByOldLK;
    private List<Policy> policies;
}

enum PermissionType {
    CHILD, PERSONAL
}

enum Gender {
    MALE, FEMALE
}

@Getter @Setter
class Policy {
    private int order;
    private String ehrId;
    private PermissionType permissionType;
    private Gender gender;
    private String omsNumber;
    private String policyName;
    private String birthDate;
    private boolean undeletable;
}