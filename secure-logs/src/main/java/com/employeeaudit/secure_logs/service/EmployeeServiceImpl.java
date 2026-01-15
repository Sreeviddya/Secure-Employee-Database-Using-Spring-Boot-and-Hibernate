package com.employeeaudit.secure_logs.service;


import com.employeeaudit.secure_logs.model.ActionLog;
import com.employeeaudit.secure_logs.model.Employee;
import com.employeeaudit.secure_logs.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.employeeaudit.secure_logs.config.SecurityConstants;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ActionLogService actionLogService;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, ActionLogService actionLogService) {
        this.employeeRepository = employeeRepository;
        this.actionLogService = actionLogService;
    }

    private String getCurrentUserRole() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) return "SYSTEM";
        String username = auth.getName();
        if (SecurityConstants.ADMIN_USERNAME.equals(username)) return SecurityConstants.ROLE_ADMIN;
        if (SecurityConstants.MANAGER_USERNAME.equals(username)) return SecurityConstants.ROLE_MANAGER;
        if (SecurityConstants.EDITOR_USERNAME.equals(username)) return SecurityConstants.ROLE_EDITOR;
        if (SecurityConstants.READER_USERNAME.equals(username)) return SecurityConstants.ROLE_READER;
        return "SYSTEM";
    }

    private void logEmployeeAction(Employee emp, String action) {
        ActionLog log = new ActionLog();
        log.setEmpId(emp.getEmpId());
        log.setName(emp.getName());
        log.setDepartment(emp.getDepartment());
        log.setDesignation(emp.getDesignation());
        log.setAction(action);
        String role = getCurrentUserRole();
        log.setRole(role);
        log.setExecutedBy(role);
        actionLogService.logAction(log);
    }

    private void logEmployeeAction(List<Employee> employees, String action) {
        for (Employee emp : employees) {
            logEmployeeAction(emp, action);
        }
    }

    @Override
    public Employee createEmployee(Employee employee) {
        Employee saved = employeeRepository.save(employee);
        logEmployeeAction(saved, "CREATE");
        return saved;
    }

    @Override
    public List<Employee> addEmployees(List<Employee> employees) {
        List<Employee> savedList = employeeRepository.saveAll(employees);
        logEmployeeAction(savedList, "BULK_CREATE");
        return savedList;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        logEmployeeAction(employees, "READ_ALL");
        return employees;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        logEmployeeAction(emp, "READ");
        return emp;
    }

    @Override
    public List<Employee> getMultipleEmployees(List<Long> ids) {
        List<Employee> employees = employeeRepository.findAllById(ids);
        logEmployeeAction(employees, "BULK_READ");
        return employees;
    }

    @Override
    public Employee updateEmployeeById(Long id, Employee employee) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (employee.getName() != null) existing.setName(employee.getName());
        if (employee.getDepartment() != null) existing.setDepartment(employee.getDepartment());
        if (employee.getDesignation() != null) existing.setDesignation(employee.getDesignation());
        if (employee.getRole() != null) existing.setRole(employee.getRole());

        Employee updated = employeeRepository.save(existing);
        logEmployeeAction(updated, "UPDATE");
        return updated;
    }

    @Override
    public Employee updateEmployeeByEmpId(String empId, Employee employee) {
        Employee existing = employeeRepository.findByEmpId(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (employee.getName() != null) existing.setName(employee.getName());
        if (employee.getDepartment() != null) existing.setDepartment(employee.getDepartment());
        if (employee.getDesignation() != null) existing.setDesignation(employee.getDesignation());
        if (employee.getRole() != null) existing.setRole(employee.getRole());

        Employee updated = employeeRepository.save(existing);
        logEmployeeAction(updated, "UPDATE");
        return updated;
    }

    @Override
    public List<Employee> updateEmployeesById(List<String> empIds, Employee employee) {
        List<Employee> employees = employeeRepository.findByEmpIdIn(empIds);
        for (Employee existing : employees) {
            if (employee.getName() != null) existing.setName(employee.getName());
            if (employee.getDepartment() != null) existing.setDepartment(employee.getDepartment());
            if (employee.getDesignation() != null) existing.setDesignation(employee.getDesignation());
            if (employee.getRole() != null) existing.setRole(employee.getRole());
        }
        List<Employee> updatedList = employeeRepository.saveAll(employees);
        logEmployeeAction(updatedList, "BULK_UPDATE");
        return updatedList;
    }

    @Override
    public Employee updateProfile(String empId, Employee employee) {
        return updateEmployeeByEmpId(empId, employee);
    }

    @Override
    public Employee updateRole(String empId, Employee employee) {
        return updateEmployeeByEmpId(empId, employee);
    }

    @Override
    public Employee updateSalary(String empId, Employee employee) {
        return updateEmployeeByEmpId(empId, employee);
    }

    @Override
    public List<Employee> bulkUpdateRole(List<String> empIds, Employee employee) {
        return updateEmployeesById(empIds, employee);
    }

    @Override
    public List<Employee> bulkUpdateSalary(List<String> empIds, Employee employee) {
        return updateEmployeesById(empIds, employee);
    }

    @Override
    public Employee genericUpdate(String empId, Employee employee) {
        return updateEmployeeByEmpId(empId, employee);
    }

    @Override
    public void deleteEmployee(String empId) {
        Employee existing = employeeRepository.findByEmpId(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        employeeRepository.delete(existing);
        logEmployeeAction(existing, "DELETE");
    }

    @Override
    public void bulkDeleteEmployees(List<String> empIds) {
        List<Employee> employees = employeeRepository.findByEmpIdIn(empIds);
        employeeRepository.deleteAll(employees);
        logEmployeeAction(employees, "BULK_DELETE");
    }

    @Override
    public void hardDeleteEmployee(String empId) {
        Employee existing = employeeRepository.findByEmpId(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        employeeRepository.delete(existing);
        logEmployeeAction(existing, "HARD_DELETE");
    }

    @Override
    public boolean existsByEmpId(String empId) {
        boolean exists = employeeRepository.existsByEmpId(empId);
        if (exists) {
            Employee emp = employeeRepository.findByEmpId(empId).get();
            logEmployeeAction(emp, "CHECK_EXISTENCE");
        }
        return exists;
    }

    @Override
    public Employee getEmployee(String empId, String editorId, String editorName) {
        Employee existing = employeeRepository.findByEmpId(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // log access
        ActionLog log = new ActionLog();
        log.setEmpId(existing.getEmpId());
        log.setName(existing.getName());
        log.setDepartment(existing.getDepartment());
        log.setDesignation(existing.getDesignation());
        log.setAction("READ");
        log.setRole(editorId);
        log.setExecutedBy(editorName);

        actionLogService.logAction(log);

        return existing;
    }
}

