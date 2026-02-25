package com.inomax.taskmanager.contoller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inomax.taskmanager.model.Task;
import com.inomax.taskmanager.service.TaskService;

import java.util.*;

@RestController
@RequestMapping("/tasks")
//@RequiredArgsConstructor
public class TaskController {

	private final TaskService taskservice;
	
	public TaskController(TaskService taskservice) {
		this.taskservice = taskservice;
	}
	
	@GetMapping
	public List<Task> getTasks(){
		return taskservice.getAllTasks();
	}
	
	 @PostMapping
	 public Task addTask(@RequestBody Task task){
	     return taskservice.addTask(task);
	}
	 
	 
	 @PutMapping("/{id}")
	 public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
		 
		 return taskservice.updateTask(id, task);
	 }
	 
	 @DeleteMapping("/{id}")
	 public String deleteTask(@PathVariable Long id){
	     return taskservice.deleteTask(id);
	 }
}
