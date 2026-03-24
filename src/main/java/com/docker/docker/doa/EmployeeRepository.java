package com.docker.docker.doa;

import com.docker.docker.dto.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

  boolean existsByEmployeeName(String employeeName);
}
