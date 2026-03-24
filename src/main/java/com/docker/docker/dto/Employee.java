package com.docker.docker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

  @Id
  private String id;
  private String employeeName;
  private String companyName;
  private String designation;
  private int age;

}
