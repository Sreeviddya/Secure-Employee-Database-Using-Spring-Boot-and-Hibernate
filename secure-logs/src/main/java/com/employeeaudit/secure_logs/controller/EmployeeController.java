package com.employeeaudit.secure_logs.controller;

import com.employeeaudit.secure_logs.model.Employee;
import com.employeeaudit.secure_logs.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@Slf4j
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("addEmployee")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "')")
    public Employee createEmployee(@RequestBody Employee employee) {
        log.info("CREATE_EMPLOYEE action triggered for empId={}", employee.getEmpId());
        return employeeService.createEmployee(employee);
    }

    @PostMapping("addMultipleEmployees")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "')")
    public List<Employee> addEmployees(@RequestBody List<Employee> employee) {
        log.info("BULK_CREATE_EMPLOYEE action triggered. Count={}", employee.size());
        return employeeService.addEmployees(employee);
    }

    @GetMapping("getAllEmployees")
    @PreAuthorize("permitAll()")
    public List<Employee> getAllEmployees() {
        log.info("GET_ALL_EMPLOYEES action triggered");
        return employeeService.getAllEmployees();
    }

    @GetMapping("getEmployeeById/{id}")
    @PreAuthorize("permitAll()")
    public Employee getEmployeeById(@PathVariable Long id) {
        log.info("GET_EMPLOYEE_BY_DB_ID action triggered for id={}", id);
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("getMultipleEmployeesById")
    @PreAuthorize("permitAll()")
    public List<Employee> getMultipleEmployees(@RequestParam List<Long> id) {
        log.info("GET_MULTIPLE_EMPLOYEES_BY_DB_ID action triggered for ids={}", id);
        return employeeService.getMultipleEmployees(id);
    }

    @PutMapping("updateEmployeeById/{id}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long id, @RequestBody Employee employee) {
        log.info("UPDATE_EMPLOYEE_BY_DB_ID action triggered for id={}", id);
        Employee updated = employeeService.updateEmployeeById(id, employee);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("updateEmployeeByEmpId/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<Employee> updateEmployeeByEmpId(@PathVariable String empId, @RequestBody Employee employee) {
        log.info("UPDATE_EMPLOYEE_BY_EMP_ID action triggered for empId={}", empId);
        Employee updated = employeeService.updateEmployeeByEmpId(empId, employee);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("updateMultipleEmployeesByEmpId")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<List<Employee>> updateEmployees(@RequestParam List<String> empId, @RequestBody Employee employee) {
        log.info("BULK_UPDATE_EMPLOYEE action triggered for empIds={}", empId);
        return ResponseEntity.ok(employeeService.updateEmployeesById(empId, employee));
    }

    @PatchMapping("updateProfile/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<Employee> updateProfile(@PathVariable String empId, @RequestBody Employee employee) {
        log.info("UPDATE_PROFILE action triggered for empId={}", empId);
        return ResponseEntity.ok(employeeService.updateProfile(empId, employee));
    }

    @PatchMapping("updateRole/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<Employee> updateRole(@PathVariable String empId, @RequestBody Employee employee) {
        log.info("UPDATE_ROLE action triggered for empId={}", empId);
        return ResponseEntity.ok(employeeService.updateRole(empId, employee));
    }

    @PatchMapping("updateSalary/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<Employee> updateSalary(@PathVariable String empId, @RequestBody Employee employee) {
        log.info("UPDATE_SALARY action triggered for empId={}", empId);
        return ResponseEntity.ok(employeeService.updateSalary(empId, employee));
    }

    @PatchMapping("bulkUpdateAccessRole/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<List<Employee>> bulkRoleUpdate(@RequestParam List<String> empId, @RequestBody Employee employee) {
        log.info("BULK_UPDATE_ROLE action triggered for empIds={}", empId);
        return ResponseEntity.ok(employeeService.bulkUpdateRole(empId, employee));
    }

    @PatchMapping("bulkUpdateSalary/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<List<Employee>> bulkSalaryUpdate(@RequestParam List<String> empId, @RequestBody Employee employee) {
        log.info("BULK_UPDATE_SALARY action triggered for empIds={}", empId);
        return ResponseEntity.ok(employeeService.bulkUpdateSalary(empId, employee));
    }

    @PatchMapping("genericUpdate/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "', '" + "EDITOR" + "')")
    public ResponseEntity<Employee> genericUpdate(@PathVariable String empId, @RequestBody Employee employee) {
        log.info("GENERIC_UPDATE action triggered for empId={}", empId);
        return ResponseEntity.ok(employeeService.genericUpdate(empId, employee));
    }

    @DeleteMapping("deleteEmployee/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "')")
    public ResponseEntity<String> deleteEmployee(@PathVariable String empId) {
        log.warn("SOFT_DELETE_EMPLOYEE action triggered for empId={}", empId);
        employeeService.deleteEmployee(empId);
        return ResponseEntity.ok("Employee data deleted successfully");
    }

    @DeleteMapping("bulkDeleteEmployees/{empId}")
    @PreAuthorize("hasAnyRole('" + "ADMIN" + "', '" + "MANAGER" + "')")
    public ResponseEntity<String> bulkDeleteEmployees(@RequestParam List<String> empId) {
        log.warn("BULK_SOFT_DELETE_EMPLOYEE action triggered for empIds={}", empId);
        employeeService.bulkDeleteEmployees(empId);
        return ResponseEntity.ok("Employee logs deleted successfully.");
    }

    @DeleteMapping("permanentDeleteOfEmployees/{empId}")
    @PreAuthorize("hasRole('" + "ADMIN" + "')")
    public ResponseEntity<String> hardDeleteEmployee(@PathVariable String empId) {
        log.error("HARD_DELETE_EMPLOYEE action triggered for empId={}", empId);
        employeeService.hardDeleteEmployee(empId);
        return ResponseEntity.ok("Employee Permanently Deleted.");
    }

    @RequestMapping(value = "{empId}", method = RequestMethod.HEAD)
    @PreAuthorize("permitAll()")
    public ResponseEntity<Void> headEmployee(@PathVariable String empId) {
        log.info("HEAD_EMPLOYEE_CHECK action triggered for empId={}", empId);
        boolean exists = employeeService.existsByEmpId(empId);
        return exists ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @RequestMapping(value = "{empId}", method = RequestMethod.OPTIONS)
    @PreAuthorize("permitAll()")
    public ResponseEntity<Void> optionsEmployee(@PathVariable String empId) {
        log.info("OPTIONS_EMPLOYEE action triggered for empId={}", empId);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Allow", "GET,POST,PUT,DELETE,HEAD,OPTIONS");
        return ResponseEntity.ok().headers(headers).build();
    }
}
