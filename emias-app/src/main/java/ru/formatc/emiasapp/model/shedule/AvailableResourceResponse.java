package ru.formatc.emiasapp.model.shedule;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Getter @Setter
public class AvailableResourceResponse {
    private Payload payload;

    @Getter @Setter
    public static class Payload {
        private AvailableResource availableResource;
        private List<ScheduleOfDay> scheduleOfDay;
    }

    @Getter @Setter
    public static class AvailableResource {
        private long id;
        private long lpuId;
        private String name;
        private int arType;
        private boolean specialityChangeAbility;
        private int arSpecialityId;
        private String arSpecialityName;
        private MainDoctor mainDoctor;
        private List<ReceptionType> receptionType;
        private List<ComplexResource> complexResource;
        private boolean district;
        private boolean replacement;
        private boolean nondistrict;
        private boolean availableByReferral;
    }

    @Getter @Setter
    public static class MainDoctor {
        private String specialityName;
        private int specialityId;
        private String firstName;
        private String lastName;
        private String secondName;
        private long mejiId;
        private long employeeId;
    }

    @Getter @Setter
    public static class ReceptionType {
        private int code;
        private String name;
        private String primary;
        private String home;
    }

    @Getter @Setter
    public static class ComplexResource {
        private long id;
        private String name;
        private Room room;
    }

    @Getter @Setter
    public static class Room {
        private long id;
        private String number;
        private long lpuId;
        private String lpuShortName;
        private long addressPointId;
        private String defaultAddress;
        private String availabilityDate;
    }

    @Getter @Setter
    public static class ScheduleOfDay {
        private String date;
        private List<ScheduleBySlot> scheduleBySlot;
    }

    @Getter @Setter
    public static class ScheduleBySlot {
        private long complexResourceId;
        private String cabinetNumber;
        private List<Slot> slot;
    }

    @Getter @Setter
    public static class Slot {
        private ZonedDateTime startTime;
        private ZonedDateTime endTime;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.payload.availableResource.mainDoctor.lastName).append(" ")
        .append(this.payload.availableResource.mainDoctor.firstName).append(" ")
        .append(this.payload.availableResource.mainDoctor.secondName).append("\n")
        .append(this.payload.availableResource.mainDoctor.specialityName).append("\n")
        .append(this.payload.availableResource.complexResource.get(0).room.defaultAddress).append("\n");
        List<ScheduleOfDay> scheduleOfDay = this.payload.scheduleOfDay;
        int numForChoice = 1;
        for (int i = 0; i < scheduleOfDay.size(); i++) {
            builder.append("Дата: ").append(scheduleOfDay.get(i).date).append("\n");
            for (int j = 0; j < scheduleOfDay.get(i).scheduleBySlot.size(); j++) {
                for (int k=0; k < scheduleOfDay.get(i).scheduleBySlot.get(j).slot.size(); k++) {
                    ZonedDateTime zdt = scheduleOfDay.get(i).scheduleBySlot.get(j).slot.get(k).startTime;
                    LocalDateTime ldt = zdt.toLocalDateTime();
                    ldt = ldt.plusHours(3);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
                    builder.append("    ").append(numForChoice).append(". ").append(ldt.format(formatter)).append("\n");
                    numForChoice++;
                }
            }
        }
        return builder.toString();
    }
}