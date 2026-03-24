package com.docker.docker.service;

import com.docker.docker.EmployeeMapper.EmployeeMapper;
import com.docker.docker.doa.EmployeeRepository;
import com.docker.docker.dto.Employee;
import com.docker.docker.dto.EmployeeDto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService{


  @Autowired
  private EmployeeRepository employeeRepository;

  @Autowired
  private  EmployeeMapper employeeMapper;

  @Override
  public ResponseEntity<String> saveData(EmployeeDto employeeDto) {

    if (employeeDto == null || employeeDto.getEmployeeName() == null) {
      return ResponseEntity
          .badRequest()
          .body("Employee name is required");
    }

    boolean exists = employeeRepository
        .existsByEmployeeName(employeeDto.getEmployeeName());

    if (!exists) {
      Employee employee = employeeMapper.mapDtoEmployee(employeeDto);
      employeeRepository.save(employee);

      return ResponseEntity
          .status(HttpStatus.CREATED)
          .body("Employee saved successfully");
    }

    return ResponseEntity
        .status(HttpStatus.CONFLICT)
        .body("Employee already exists");
  }

  @Override
  public List<EmployeeDto> getData() {

    return employeeRepository.findAll()
        .stream()
        .map(employeeMapper::mapEmployeeDto)
        .toList();
  }



}
