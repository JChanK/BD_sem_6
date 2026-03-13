package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.ApplicationDocumentDto;
import ru.university.visacenter.model.ApplicationDocument;

@Component
public class ApplicationDocumentMapper implements BaseMapper<ApplicationDocument, ApplicationDocumentDto> {

    @Override
    public ApplicationDocumentDto toDto(ApplicationDocument entity) {
        if (entity == null) return null;

        ApplicationDocumentDto dto = new ApplicationDocumentDto();
        dto.setId(entity.getId());
        dto.setK1(entity.getK1());
        dto.setK2(entity.getK2());

        return dto;
    }

    @Override
    public ApplicationDocument toEntity(ApplicationDocumentDto dto) {
        if (dto == null) return null;

        ApplicationDocument entity = new ApplicationDocument();
        entity.setId(dto.getId());
        entity.setK1(dto.getK1());
        entity.setK2(dto.getK2());

        return entity;
    }
}
