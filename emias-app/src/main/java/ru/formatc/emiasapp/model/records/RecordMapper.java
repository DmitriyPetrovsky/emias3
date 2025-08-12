package ru.formatc.emiasapp.model.records;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RecordMapper {
    public List<RecordDto> getRecords(AppointmentResponse appointmentResponse) {
        return appointmentResponse.getPayload().getAppointment()
                .stream()
                .map(a -> {
                    RecordDto dto = new RecordDto();
                    dto.setAppointmentId(a.getId() != null ? a.getId() : null);
                    dto.setSpecialityName(a.getToDoctor() != null ? a.getToDoctor().getSpecialityName() : null);
                    dto.setDoctorFio(a.getToDoctor() != null ? a.getToDoctor().getDoctorFio() : null);
                    dto.setLdpTypeName(a.getToLdp() != null ?  a.getToLdp().getLdpTypeName() : null);
                    dto.setStartTime(a.getStartTime());
                    dto.setAddress(a.getLpuAddress());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
