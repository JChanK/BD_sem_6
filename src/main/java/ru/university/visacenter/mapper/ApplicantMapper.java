package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.ApplicantDto;
import ru.university.visacenter.model.Applicant;

@Component
public class ApplicantMapper implements BaseMapper<Applicant, ApplicantDto> {

    @Override
    public ApplicantDto toDto(Applicant entity) {
        if (entity == null) return null;

        ApplicantDto dto = new ApplicantDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setMiddleName(entity.getMiddleName());
        dto.setDateOfBirth(entity.getDateOfBirth());
        dto.setCitizenship(entity.getCitizenship());
        dto.setDocumentNumber(entity.getDocumentNumber());
        dto.setEmail(entity.getEmail());
        dto.setTelephone(entity.getTelephone());

        return dto;
    }

    @Override
    public Applicant toEntity(ApplicantDto dto) {
        if (dto == null) return null;

        Applicant entity = new Applicant();
        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setMiddleName(dto.getMiddleName());
        entity.setDateOfBirth(dto.getDateOfBirth());
        entity.setCitizenship(dto.getCitizenship());
        entity.setDocumentNumber(dto.getDocumentNumber());
        entity.setEmail(dto.getEmail());
        entity.setTelephone(dto.getTelephone());
        return entity;
    }
}
