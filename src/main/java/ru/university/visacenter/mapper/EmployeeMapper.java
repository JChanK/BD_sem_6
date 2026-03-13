package ru.university.visacenter.mapper;

import org.springframework.stereotype.Component;
import ru.university.visacenter.dto.EmployeeDto;
import ru.university.visacenter.model.Employee;

@Component
public class EmployeeMapper implements BaseMapper<Employee, EmployeeDto> {

    @Override
    public EmployeeDto toDto(Employee entity) {
        if (entity == null) return null;

        EmployeeDto dto = new EmployeeDto();
        dto.setId(entity.getId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setMiddleName(entity.getMiddleName());
        dto.setEmail(entity.getEmail());
        dto.setTelephone(entity.getTelephone());
        dto.setDepartment(entity.getDepartment());
        dto.setPosition(entity.getPosition());
        dto.setPassportNumber(entity.getPassportNumber());

        return dto;
    }

    @Override
    public Employee toEntity(EmployeeDto dto) {
        if (dto == null) return null;

        Employee entity = new Employee();

        entity.setId(dto.getId());
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setMiddleName(dto.getMiddleName());
        entity.setEmail(dto.getEmail());
        entity.setTelephone(dto.getTelephone());
        entity.setDepartment(dto.getDepartment());
        entity.setPosition(dto.getPosition());
        entity.setPassportNumber(dto.getPassportNumber());

        return entity;
    }
}
