package com.employeeaudit.secure_logs.service;


import com.employeeaudit.secure_logs.model.ActionLog;

public interface ActionLogService {
    void logAction(ActionLog actionLog);
}
