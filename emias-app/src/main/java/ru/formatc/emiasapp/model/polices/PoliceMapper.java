package ru.formatc.emiasapp.model.polices;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PoliceMapper {
        public List<PoliceDto> getPoliceDto(PolicyResponse policyResponse) {
            return policyResponse.getPayload()
                    .getPolicies()
                    .stream()
                    .map(policy -> {
                        PoliceDto dto = new PoliceDto();
                        dto.setPoliceName(policy.getPolicyName());
                        dto.setOmsNumber(policy.getOmsNumber());
                        dto.setBirthDate(policy.getBirthDate());
                        dto.setPermissionType(policy.getPermissionType() != null ? policy.getPermissionType().toString() : null);
                        return dto;
                    })
                    .collect(Collectors.toList());
        }
}
