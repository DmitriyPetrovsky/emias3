package ru.formatc.emiasapp.model.newRecord;

import org.springframework.stereotype.Component;
import ru.formatc.emiasapp.model.specialists.ServiceResponse;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SpecialityMapper {
    public List<SpecialityDto> getSpecialitiesDto(SpecialitiesResponse specialitiesResponse) {
        return specialitiesResponse.getPayload().stream()
                .map(a -> {
                    SpecialityDto dto = new SpecialityDto();
                    dto.setSpecialityName(a.getTitle());
                    dto.setCode(a.getSpecialities().get(0).getSpecialityCode());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public List<SpecialityDto> getSpDto(ServiceResponse sr) {
        return sr.getPayload().stream()
                .filter(service -> service.getSpecialities() != null)
                .flatMap(service -> service.getSpecialities().stream()
                        .map(speciality -> {
                            SpecialityDto dto = new SpecialityDto();
                            dto.setSpecialityName(
                                    speciality.getSpecialityName() != null ?
                                            speciality.getSpecialityName() :
                                            service.getTitle()
                            );
                            dto.setCode(speciality.getSpecialityCode());
                            return dto;
                        })
                )
                .collect(Collectors.toList());
    }
}
