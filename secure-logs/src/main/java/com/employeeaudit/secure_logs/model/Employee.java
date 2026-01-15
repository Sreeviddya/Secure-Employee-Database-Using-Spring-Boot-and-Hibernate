package com.employeeaudit.secure_logs.model;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;


@Getter
@Setter
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emp_id", nullable = false, unique = true, length = 30)
    private String empId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "role", nullable = false, length = 50)
    private String role;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal salary;

    @Column(name = "date_of_joining",nullable = false)
    private LocalDate dateOfJoining;

    @Column(nullable = false, length = 100)
    private String department;

    @Column(nullable = false, length = 100)
    private String designation;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private Boolean active = true;

    public Employee() { }

    public Employee(Long id, String empId, String name, String email, String role, BigDecimal salary, LocalDate dateOfJoining, String department, String designation, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.empId = empId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.salary = salary;
        this.dateOfJoining = dateOfJoining;
        this.department = department;
        this.designation = designation;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", empId='" + empId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", salary=" + salary +
                ", dateOfJoining=" + dateOfJoining +
                ", department='" + department + '\'' +
                ", designation='" + designation + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(id, employee.id) && Objects.equals(empId, employee.empId) && Objects.equals(name, employee.name) && Objects.equals(email, employee.email) && Objects.equals(role, employee.role) && Objects.equals(salary, employee.salary) && Objects.equals(dateOfJoining, employee.dateOfJoining) && Objects.equals(department, employee.department) && Objects.equals(designation, employee.designation) && Objects.equals(createdAt, employee.createdAt) && Objects.equals(updatedAt, employee.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, empId, name, email, role, salary, dateOfJoining, department, designation, createdAt, updatedAt);
    }

}
