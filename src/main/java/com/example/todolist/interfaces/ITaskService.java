package com.example.todolist.interfaces;

import com.example.todolist.enums.TaskStatus;
import com.example.todolist.model.Task;

import java.util.List;

public interface ITaskService {
    Task getById(long id);
    List<Task> getTasks();
    void deleteById(long id);
    Task insertTask(Task task, long userId);
    Task updateStatus(Long taskId, TaskStatus newStatus, Long userId);
}
