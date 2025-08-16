package com.spring.tasks.service;

import com.spring.tasks.entity.Status;
import com.spring.tasks.entity.Task;
import com.spring.tasks.repository.TaskDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class TaskServiceImpl extends BaseServiceImpl<Task, Integer> implements TaskService {

    @Autowired
    public TaskServiceImpl(TaskDAO taskDAO) {
        super(taskDAO);
    }

    @Override
    public Task createAndSave(String description, Status status) {
        Objects.requireNonNull(description, "Description cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");

        Task task = new Task();
        task.setDescription(description);
        task.setStatus(status);

        super.save(task);

        return task;
    }
}
