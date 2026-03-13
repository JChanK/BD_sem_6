package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.VisaDto;
import ru.university.visacenter.model.Visa;

@Component
public class VisaMapper implements BaseMapper<Visa, VisaDto> {

    @Override
    public VisaDto toDto(Visa entity) {
        if (entity == null) return null;

        VisaDto dto = new VisaDto();

        dto.setId(entity.getId());
        dto.setNumber(entity.getNumber());
        dto.setIssueDate(entity.getIssueDate());
        dto.setExpiryDate(entity.getExpiryDate());
        dto.setPurposeOfIssue(entity.getPurposeOfIssue());
        dto.setType(entity.getType());
        dto.setInputApplicationId(entity.getInputApplicationId());
        return dto;
    }

    @Override
    public Visa toEntity(VisaDto dto) {
        if (dto == null) return null;

        Visa entity = new Visa();

        entity.setId(dto.getId());
        entity.setNumber(dto.getNumber());
        entity.setIssueDate(dto.getIssueDate());
        entity.setExpiryDate(dto.getExpiryDate());
        entity.setPurposeOfIssue(dto.getPurposeOfIssue());
        entity.setType(dto.getType());
        entity.setInputApplicationId(dto.getInputApplicationId());
        return entity;
    }
}
