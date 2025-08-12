package ru.formatc.emiasapp.model.doctorsInfo;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class DoctorMapper {
    public static List<Doctor> mapToDoctors(DoctorResponse response) {
        return response.getPayload().getDoctorsInfo().stream()
                .flatMap(doctorsInfo -> doctorsInfo.getAvailableResources().stream()
                        .flatMap(resource -> resource.getComplexResource().stream()
                                .filter(cr -> cr.getRoom() != null && cr.getRoom().getAvailabilityDate() != null)
                                .map(cr -> {
                                    Room room = cr.getRoom();
                                    MainDoctor doctor = resource.getMainDoctor();

                                    Doctor d = new Doctor();
                                    d.setFullName(String.format("%s %s %s",
                                            doctor.getLastName(),
                                            doctor.getFirstName(),
                                            doctor.getSecondName()));
                                    String inputDate = "2025-05-29T08:36:00+03:00";

                                    // Парсинг строки в OffsetDateTime (с учетом временной зоны)
                                    OffsetDateTime offsetDateTime = OffsetDateTime.parse(room.getAvailabilityDate());

                                    // Конвертация в LocalDateTime (без временной зоны)
                                    LocalDateTime ldt = offsetDateTime.toLocalDateTime();
                                    d.setTime(ldt);
                                    d.setAddress(doctorsInfo.getDefaultAddress());
                                    d.setAddressId(room.getAddressPointId());
                                    d.setComplexResourceId(cr.getId());
                                    d.setAvailableResourceId(resource.getId());


                                    return d;
                                })
                        )
                )
                .collect(Collectors.toList());
    }

    public static List<Doctor> mapToUnavailableDoctors(DoctorResponse response) {
        if (response == null || response.getPayload() == null) {
            return Collections.emptyList();
        }

        List<Doctor> result = response.getPayload().getNotAvailableDoctors().stream()
                .flatMap(resource -> {
                    if (resource.getMainDoctor() == null || resource.getComplexResource() == null) {
                        return Stream.empty();
                    }

                    return resource.getComplexResource().stream()
                            .map(cr -> {
                                MainDoctor doctor = resource.getMainDoctor();

                                Doctor d = new Doctor();
                                // Форматирование ФИО с проверкой на null
                                d.setFullName(formatFullName(
                                        doctor.getLastName(),
                                        doctor.getFirstName(),
                                        doctor.getSecondName()
                                ));
                                //d.setComplexResourceId(cr.getId());
                                //d.setAvailableResourceId(resource.getId());

                                return d;
                            });
                })
                .collect(Collectors.toList());
        return result.stream().distinct().collect(Collectors.toList());
    }

    // Вспомогательный метод для форматирования ФИО
    private static String formatFullName(String lastName, String firstName, String secondName) {
        return Stream.of(lastName, firstName, secondName)
                .filter(Objects::nonNull)
                .collect(Collectors.joining(" "));
    }

    public static List<Doctor> mapToAllDoctors(DoctorResponse response) {
        if (response == null || response.getPayload() == null) {
            return Collections.emptyList();
        }
        List<Doctor> combined = new ArrayList<>();
        combined.addAll(mapToDoctors(response));
        combined.addAll(mapToUnavailableDoctors(response));
        return combined;
    }
}
