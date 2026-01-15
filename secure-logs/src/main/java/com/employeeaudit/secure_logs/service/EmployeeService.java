package com.employeeaudit.secure_logs.service;

import com.employeeaudit.secure_logs.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    List<Employee> addEmployees(List<Employee> employees);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    List<Employee> getMultipleEmployees(List<Long> ids);

    Employee updateEmployeeById(Long id, Employee employee);

    Employee updateEmployeeByEmpId(String empId, Employee employee);

    List<Employee> updateEmployeesById(List<String> empIds, Employee employee);

    Employee updateProfile(String empId, Employee employee);

    Employee updateRole(String empId, Employee employee);

    Employee updateSalary(String empId, Employee employee);

    List<Employee> bulkUpdateRole(List<String> empIds, Employee employee);

    List<Employee> bulkUpdateSalary(List<String> empIds, Employee employee);

    Employee genericUpdate(String empId, Employee employee);

    void deleteEmployee(String empId);

    void bulkDeleteEmployees(List<String> empIds);

    void hardDeleteEmployee(String empId);

    boolean existsByEmpId(String empId);

    Employee getEmployee(String empId, String editorId, String editorName);
}
