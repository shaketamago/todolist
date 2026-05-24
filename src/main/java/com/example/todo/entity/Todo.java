package com.example.todo.entity;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Todo {
	
	@Id
	private Integer id;
	private String content;
	private String user;
	@Column("deadline")
	private LocalDate deadLine;
	@Column("createdAt")
	private LocalDate createdAt; 
	

}
