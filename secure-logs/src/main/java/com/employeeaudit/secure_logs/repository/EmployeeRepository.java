
package com.employeeaudit.secure_logs.repository;
import com.employeeaudit.secure_logs.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    Optional<Employee> findByEmpId(String empId);

    List<Employee> findByEmpIdIn(List<String> empIds);

    boolean existsByEmpId(String empId);


}
