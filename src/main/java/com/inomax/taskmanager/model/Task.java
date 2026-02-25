package com.inomax.taskmanager.model;


import lombok.*;


@Data  					//Getter + Setter + toString + equals + hashCode
@AllArgsConstructor		//Constructor with all fields
@NoArgsConstructor		//Empty constructor

public class Task {
	
		private Long id;
		private String title;
		private String status;	
		
		public Task(Long id, String title, String status) {
		    this.id = id;
		    this.title = title;
		    this.status = status;
		}
		
		
		//getters
		public Long getId() { return id; }
		public String getTitle() { return title; }
		public String getStatus() { return status; }
		
		
		//setters
		public void setTitle(String title){
		    this.title = title;
		}

		public void setStatus(String status){
		    this.status = status;
		}
		
}
