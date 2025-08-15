package com.spring.tasks.repository;

import com.spring.tasks.entity.Task;
import org.springframework.stereotype.Repository;

@Repository
public class TaskImpl extends BaseImpl<Task, Integer> implements TaskDAO {
    public TaskImpl() {
        super(Task.class);
    }
}
