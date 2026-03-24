package com.docker.docker.service;

import com.docker.docker.dto.EmployeeDto;
import java.util.List;
import org.springframework.http.ResponseEntity;

public interface EmployeeService {

  ResponseEntity<String> saveData(EmployeeDto employeeDto);

  List<EmployeeDto> getData();
}
