package com.app.toDOApp.Service;

import com.app.toDOApp.Models.Task;
import com.app.toDOApp.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;
    public List<Task> getallTask() {
        return taskRepository.findAll();
    }

    public void createTask(String title)
    {
      Task tasks=new Task();
      tasks.setTitle(title);
      tasks.setCompleted(false);
      taskRepository.save(tasks);
    }

    public void deleteTask(Long num)
    {
        taskRepository.deleteById(num);
    }

    public void toggleTask(Long num) {

        Task task=taskRepository.findById(num).
                orElseThrow(()->new IllegalArgumentException("invalid task id"));
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);

    }
}
