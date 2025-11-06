package com.example.todo_list.to_do.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_list.to_do.model.Task;
import com.example.todo_list.to_do.service.TaskService;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/tasks")
public class TaskController 
{
	private final TaskService taskService;
	
	public TaskController(TaskService taskService)
	{
		this.taskService=taskService;
	}
	
	@GetMapping
    public List<Task> getAllTasks() 
    { 
    	return taskService.getAllTasks(); 
    }
    
	@GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) 
    {
        Task task = taskService.getTaskById(id);
        return task != null ? ResponseEntity.ok(task) : ResponseEntity.notFound().build();
    }
    
	@PostMapping
    public Task createTask(@RequestBody Task task) 
    { 
    	return taskService.CreateTask(task); 
    }
    
	@PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task updatedTask) 
    {
        return ResponseEntity.ok(taskService.updateTask(id, updatedTask));
    }
    
	@DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) 
    {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
