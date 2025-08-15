package com.spring.tasks.controller;

import com.spring.tasks.dto.TaskInfo;
import com.spring.tasks.entity.Task;
import com.spring.tasks.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = Objects.requireNonNull(taskService, "TaskService cannot be null");
    }

    @PostMapping("/create")
    public String createTask(@ModelAttribute TaskInfo taskInfo, Model model) {
        validateTaskInfo(taskInfo);

        Task task = taskService.createAndSave(taskInfo.getDescription(), taskInfo.getStatus());
        model.addAttribute("createTask", task);

        return "redirect:/tasks/main";
    }

    @PostMapping("/update/{id}")
    public String updateTask(@PathVariable("id") Integer id,
                             @ModelAttribute TaskInfo taskInfo) {
        validateTaskId(id);

        validateTaskInfo(taskInfo);

        Task task = new Task();
        task.setId(id);
        task.setDescription(taskInfo.getDescription());
        task.setStatus(taskInfo.getStatus());

        taskService.update(task);

        return "redirect:/tasks/main";
    }

    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable("id") Integer id) {
        validateTaskId(id);

        taskService.deleteById(id);

        return "redirect:/tasks/main";
    }

    @GetMapping("/main")
    public String getTasksFindPage(
            @RequestParam(name = "pageNumber", defaultValue = "0") Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = "5") Integer pageSize,
            Model model) {
        if (pageNumber < 0) {
            logger.error("Page cannot be < 0");
            throw new IllegalArgumentException("Page cannot be < 0");
        }

        if (pageSize <= 0) {
            logger.error("Page cannot be < 0");
            throw new IllegalArgumentException("Page cannot be < 0");
        }

        List<TaskInfo> list = taskService.findPage(pageNumber, pageSize).stream()
                .map(this::toTaskInfo)
                .toList();

        int startIndex = pageNumber * pageSize;
        int totalTasks = taskService.getAllCount();
        int totalPages = (int) Math.ceil((double) totalTasks / pageSize);

        model.addAttribute("tasks", list);
        model.addAttribute("taskCount", totalTasks);
        model.addAttribute("taskInfo", new TaskInfo());

        model.addAttribute("startIndex", startIndex);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("currentPage", pageNumber);
        model.addAttribute("pageSize", pageSize);

        return "main";
    }

    private TaskInfo toTaskInfo(Task task) {
        if (task == null) {
            return null;
        }

        TaskInfo taskInfo = new TaskInfo();
        taskInfo.setId(task.getId());
        taskInfo.setDescription(task.getDescription());
        taskInfo.setStatus(task.getStatus());

        return taskInfo;
    }

    private void validateTaskId(Integer id) {
        if (id == null) {
            logger.error("ID cannot be null");
            throw new NullPointerException("ID cannot be null");
        }

        if (id < 0) {
            logger.error("ID cannot be < 0");
            throw new IllegalArgumentException("ID cannot be < 0");
        }
    }

    private void validateTaskInfo(TaskInfo taskInfo) {
        if (taskInfo == null) {
            logger.error("TaskInfo cannot be null");
            throw new NullPointerException("TaskInfo cannot be null");
        }

        if (taskInfo.getDescription() == null) {
            logger.error("Task description cannot be null");
            throw new NullPointerException("Task description cannot be null");
        } else if (taskInfo.getDescription().length() > 100) {
            logger.error("Task description length cannot be > 100");
            throw new IllegalArgumentException("Task description length cannot be > 100");
        }

        if (taskInfo.getStatus() == null) {
            logger.error("Task status cannot be null");
            throw new NullPointerException("Task status cannot be null");
        }
    }
}
