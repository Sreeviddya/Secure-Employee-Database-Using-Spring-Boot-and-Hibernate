package com.employeeaudit.secure_logs.service;

import com.employeeaudit.secure_logs.model.ActionLog;
import com.employeeaudit.secure_logs.repository.ActionLogRepository;
import org.springframework.stereotype.Service;

@Service
public class ActionLogServiceImpl implements ActionLogService {

    private final ActionLogRepository actionLogRepository;

    public ActionLogServiceImpl(ActionLogRepository actionLogRepository) {
        this.actionLogRepository = actionLogRepository;
    }

    @Override
    public void logAction(ActionLog actionLog) {
        actionLogRepository.save(actionLog);
    }
}
