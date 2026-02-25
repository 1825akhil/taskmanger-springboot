package com.inomax.taskmanager.service;

import org.springframework.stereotype.Service;

import com.inomax.taskmanager.model.Task;

import java.util.*;


@Service
public class TaskService {
		
		private List<Task>  tasks = new ArrayList<>();
		
		
		
		public TaskService() {
			tasks.add(new Task(1L,"Learn Spring","Pending"));
	        tasks.add(new Task(2L,"Revise SQL","Done"));
		}
		//get tasks
		public List<Task> getAllTasks(){
			return tasks;
		}
		
		
		//add tasks
		public Task addTask(Task task) {
			tasks.add(task);
			return task;
			
		}
		
		
		//update tasks
		public Task updateTask(Long id, Task updatedTask) {
			for(Task t : tasks) {
				if(t.getId().equals(id)) {
					t.setTitle(updatedTask.getTitle());
					t.setStatus(updatedTask.getStatus());
					return t;
				}
			}
			return null;
		}
		
		
		//delete task
		public String deleteTask(Long id){
		    tasks.removeIf(t -> t.getId().equals(id));
		    return "Task Deleted";
		}
}
