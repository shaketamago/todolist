package com.example.todo.form;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class TodoForm {
		private Integer id;
		@NotBlank
		private String content;
		private String user;
		private LocalDate deadLine;

	}

