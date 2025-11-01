package com.app.todoapp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.todoapp.models.Task;
//import com.app.todoapp.controller.Task;
import com.app.todoapp.repository.TaskRepository;

@Service
public class TaskService {

	private final TaskRepository taskrepository;
	
	public TaskService(TaskRepository taskrepository) {
		this.taskrepository=taskrepository;
	}
	public List<Task> getAllTask() {
		
		return taskrepository.findAll();//redy method 
	}
	public void createTask(String title) {
		Task task=new Task();
		task.setTitle(title);
		task.setCompleted(false);
		taskrepository.save(task);
		
	}
	public void deleteTask(Long id) {
		taskrepository.deleteById(id);;
		
	}
	public void toggleTask(Long id) {
        Task task = taskrepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid task ID: " + id));

        task.setCompleted(!task.isCompleted());
        taskrepository.save(task);
    }
		
	

}
