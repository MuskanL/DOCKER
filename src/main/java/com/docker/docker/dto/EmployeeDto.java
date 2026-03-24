package com.docker.docker.dto;


import lombok.Data;

@Data
public class EmployeeDto {

  private String employeeName;
  private String companyName;
  private String designation;
  private int age;

}
