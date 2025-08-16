package com.spring.tasks.service;

import com.spring.tasks.entity.Status;
import com.spring.tasks.entity.Task;

public interface TaskService extends BaseService<Task, Integer> {
    Task createAndSave(String description, Status status);
}
