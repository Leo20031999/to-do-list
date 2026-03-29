package com.example.todolist.service;

import com.example.todolist.enums.TaskStatus;
import com.example.todolist.interfaces.ITaskService;
import com.example.todolist.model.Task;
import com.example.todolist.model.User;
import com.example.todolist.repository.TaskRepository;
import com.example.todolist.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService implements ITaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository){
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Task getById(long id) {
        return taskRepository.getReferenceById(id);
    }

    public List<Task> getTasks() {
        return taskRepository.findAll();
    }

    public void deleteById(long id) {
        taskRepository.deleteById(id);
    }

    public Task insertTask(Task task, long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        task.setUser(user);
        task.setStatus(TaskStatus.PENDING);
        task.setCreatedAt(LocalDateTime.now());

        return taskRepository.save(task);
    }

    @Override
    public Task updateStatus(Long taskId, TaskStatus newStatus, Long userId) {
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));
        if(!task.getUser().getId().equals(userId)) throw new RuntimeException("Denied Access");
        task.setStatus(newStatus);
        return taskRepository.save(task);
    }
}
