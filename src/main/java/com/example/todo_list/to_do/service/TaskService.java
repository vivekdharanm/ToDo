package com.example.todo_list.to_do.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.todo_list.to_do.model.Task;
import com.example.todo_list.to_do.repository.TaskRepository;

@Service
public class TaskService
{
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository)
	{
		this.taskRepository=taskRepository;
	}
	
	public List<Task> getAllTasks()
	{
		return taskRepository.findAll();
	}
	
	public Task getTaskById(Long id)
	{
		return taskRepository.findById(id).orElse(null);
	}
	
	public Task CreateTask(Task task)
	{
		return taskRepository.save(task);
	}
	
	public Task updateTask(Long id, Task updatedTask)
	{
		Task existing = taskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setCompleted(updatedTask.isCompleted());
        return taskRepository.save(existing);
	}
	
	public void deleteTask(Long id)
	{
		taskRepository.deleteById(id);
	}
}
