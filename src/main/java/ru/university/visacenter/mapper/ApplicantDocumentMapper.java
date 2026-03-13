package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.ApplicantDocumentDto;
import ru.university.visacenter.model.ApplicantDocument;

@Component
public class ApplicantDocumentMapper implements BaseMapper<ApplicantDocument, ApplicantDocumentDto>{

    @Override
    public ApplicantDocumentDto toDto(ApplicantDocument entity) {
        if (entity == null) return null;

        ApplicantDocumentDto dto = new ApplicantDocumentDto();

        dto.setId(entity.getId());
        dto.setInvitationAvailable(entity.getInvitationAvailable());
        dto.setIssueDate(entity.getIssueDate());
        dto.setValidityPeriod(entity.getValidityPeriod());
        dto.setMandatory(entity.getMandatory());
        dto.setIssuingOrganization(entity.getIssuingOrganization());
        dto.setPreviousEntry(entity.getPreviousEntry());
        return dto;
    }

    @Override
    public ApplicantDocument toEntity(ApplicantDocumentDto dto) {
        if (dto == null) return null;

        ApplicantDocument entity = new ApplicantDocument();

        entity.setId(dto.getId());
        entity.setInvitationAvailable(dto.getInvitationAvailable());
        entity.setIssueDate(dto.getIssueDate());
        entity.setValidityPeriod(dto.getValidityPeriod());
        entity.setMandatory(dto.getMandatory());
        entity.setIssuingOrganization(dto.getIssuingOrganization());
        entity.setPreviousEntry(dto.getPreviousEntry());
        return entity;
    }
}
