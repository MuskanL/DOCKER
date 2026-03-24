package com.docker.docker.EmployeeMapper;


import com.docker.docker.dto.Employee;
import com.docker.docker.dto.EmployeeDto;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface EmployeeMapper {


  Employee mapDtoEmployee(EmployeeDto employeeDto);

  EmployeeDto mapEmployeeDto(Employee employee);
}
