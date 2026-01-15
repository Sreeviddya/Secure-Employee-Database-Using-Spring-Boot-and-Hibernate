package com.employeeaudit.secure_logs.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;


@Setter
@Getter
@Entity
@Table(name = "action_log")
public class ActionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emp_id", nullable = false, length = 30)
    private String empId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "department", nullable = false, length = 100)
    private String department;

    @Column(name = "designation", nullable = false, length = 150)
    private String designation;

    @Column(name = "action", nullable = false, length = 100)
    private String action;

    @Column(name = "role", nullable = false, length = 30)
    private String role;

    @Column(name = "executed_by", nullable = false, length = 150)
    private String executedBy;

    @CreationTimestamp
    @Column(name = "action_time", nullable = false, updatable = false)
    private LocalDateTime actionTime;

    public ActionLog() { }

    public ActionLog(Long id, String empId, String name, String department, String designation,
                     String actionRole, String action, String editorId, String editorName, LocalDateTime actionTime) {
        this.id = id;
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.action = action;
        this.role = role;
        this.executedBy = executedBy;
        this.actionTime = actionTime;
    }

    @Override
    public String toString() {
        return "ActionLog{" +
                "id=" + id +
                ", empId='" + empId + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", designation='" + designation + '\'' +
                ", action='" + action + '\'' +
                ", role='" + role + '\'' +
                ", executedBy='" + executedBy + '\'' +
                ", actionTime=" + actionTime +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ActionLog actionLog = (ActionLog) o;
        return Objects.equals(id, actionLog.id) &&
                Objects.equals(empId, actionLog.empId) &&
                Objects.equals(name, actionLog.name) &&
                Objects.equals(department, actionLog.department) &&
                Objects.equals(designation, actionLog.designation) &&
                Objects.equals(action, actionLog.action) &&
                Objects.equals(role, actionLog.role) &&
                Objects.equals(executedBy, actionLog.executedBy) &&
                Objects.equals(actionTime, actionLog.actionTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, empId, name, department, designation, action, role, executedBy, actionTime);
    }
}
