package com.example.todo_list.to_do.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo_list.to_do.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>
{
	

}
