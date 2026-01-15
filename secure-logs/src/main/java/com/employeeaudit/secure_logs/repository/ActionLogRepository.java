package com.employeeaudit.secure_logs.repository;

import com.employeeaudit.secure_logs.model.ActionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ActionLogRepository extends JpaRepository<ActionLog, Long> {
}
