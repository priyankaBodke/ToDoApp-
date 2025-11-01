package com.app.todoapp.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.todoapp.models.Task;
import com.app.todoapp.services.TaskService;

@Controller
//@RequestMapping("/tasks")
public class TaskController {
	private final TaskService taskservice;
	
	//constructor injection
	
	public TaskController(TaskService taskservice) {
		this.taskservice=taskservice;
	}
	@GetMapping
	public String getTasks(Model model) {
		List<Task> tasks=taskservice.getAllTask();
		//thymeleaf dependenciy use for return the .html page (tasks)
		model.addAttribute("tasks", tasks);
		return"tasks";//we create this as html file as a view
	}
	@PostMapping
	public String createTask(@RequestParam String title) {
		taskservice.createTask(title);
		return"redirect:/";
	}
	@GetMapping("/{id}/delete")
	public String deleteTask(@PathVariable Long id) {
		taskservice.deleteTask(id);
		return"redirect:/";
	}
	@GetMapping("/{id}/toggle")
	public String toggleTask(@PathVariable Long id) {
		taskservice.toggleTask(id);
		return"redirect:/";
	}
}
