package com.app.toDOApp.Controller;

import com.app.toDOApp.Models.Task;
import com.app.toDOApp.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    public TaskService taskService;

    @GetMapping
    public String getTasks(Model model) {
        List<Task> tasks = taskService.getallTask();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping
    public String createTask(@RequestParam String title) {
        taskService.createTask(title);

        return "redirect:/";
    }

    @GetMapping("/{num}/delete")
    public String deleteTasks(@PathVariable Long num) {
        taskService.deleteTask(num);

        return "redirect:/";
    }

    @GetMapping("/{num}/toggle")
    public String toggletasks(@PathVariable Long num) {
        taskService.toggleTask(num);

        return "redirect:/";
    }
}
