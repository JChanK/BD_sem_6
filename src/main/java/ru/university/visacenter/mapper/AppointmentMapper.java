package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.AppointmentDto;
import ru.university.visacenter.model.Appointment;

@Component
public class AppointmentMapper implements BaseMapper<Appointment, AppointmentDto> {

    @Override
    public AppointmentDto toDto(Appointment entity) {
        if (entity == null) return null;

        AppointmentDto dto = new AppointmentDto();
        dto.setId(entity.getId());
        dto.setWindowNumber(entity.getWindowNumber());
        dto.setEmployeeNotes(entity.getEmployeeNotes());
        dto.setApplicationStatus(entity.getApplicationStatus());
        dto.setAppointmentType(entity.getAppointmentType());
        dto.setAppointmentDate(entity.getAppointmentDate());
        dto.setAppointmentTime(entity.getAppointmentTime());
        dto.setEmployeeId(entity.getEmployeeId());
        dto.setApplicantId(entity.getApplicantId());
        return dto;
    }

    @Override
    public Appointment toEntity(AppointmentDto dto) {
        if (dto == null) return null;

        Appointment entity = new Appointment();
        entity.setId(dto.getId());
        entity.setWindowNumber(dto.getWindowNumber());
        entity.setEmployeeNotes(dto.getEmployeeNotes());
        entity.setApplicationStatus(dto.getApplicationStatus());
        entity.setAppointmentType(dto.getAppointmentType());
        entity.setAppointmentDate(dto.getAppointmentDate());
        entity.setAppointmentTime(dto.getAppointmentTime());
        entity.setEmployeeId(dto.getEmployeeId());
        entity.setApplicantId(dto.getApplicantId());
        return entity;
    }
}