package com.docker.docker.controller;


import com.docker.docker.dto.EmployeeDto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.docker.docker.service.EmployeeService;

@RestController
@RequestMapping("/v1/docker/employee")
public class EmployeeController {

  @Autowired
  private EmployeeService employeeService;

  @PostMapping("save")
  private ResponseEntity<String> saveEmployeeController(@RequestBody EmployeeDto employeeDto)
  {
    return employeeService.saveData(employeeDto);
  }



  @GetMapping
  private List<EmployeeDto> getEmployee()
  {
    return employeeService.getData();
  }

}
