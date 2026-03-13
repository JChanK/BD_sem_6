package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.VisaApplicationDto;
import ru.university.visacenter.model.VisaApplication;

@Component
public class VisaApplicationMapper implements BaseMapper<VisaApplication, VisaApplicationDto> {

    @Override
    public VisaApplicationDto toDto(VisaApplication entity) {

        if (entity == null) return null;

        VisaApplicationDto dto = new VisaApplicationDto();

        dto.setId(entity.getId());
        dto.setApplicationDate(entity.getApplicationDate());
        dto.setVisaType(entity.getVisaType());
        dto.setApplicationStatus(entity.getApplicationStatus());
        dto.setConsularFee(entity.getConsularFee());
        dto.setApplicationNumber(entity.getApplicationNumber());
        dto.setPaymentStatus(entity.getPaymentStatus());
        dto.setEmployeeId(entity.getEmployeeId());
        dto.setApplicantId(entity.getApplicantId());
        return dto;
    }

    @Override
    public VisaApplication toEntity(VisaApplicationDto dto) {

        if (dto == null) return null;

        VisaApplication entity = new VisaApplication();

        entity.setId(dto.getId());
        entity.setApplicationDate(dto.getApplicationDate());
        entity.setVisaType(dto.getVisaType());
        entity.setApplicationStatus(dto.getApplicationStatus());
        entity.setConsularFee(dto.getConsularFee());
        entity.setApplicationNumber(dto.getApplicationNumber());
        entity.setPaymentStatus(dto.getPaymentStatus());
        entity.setEmployeeId(dto.getEmployeeId());
        entity.setApplicantId(dto.getApplicantId());
        return entity;
    }
}
