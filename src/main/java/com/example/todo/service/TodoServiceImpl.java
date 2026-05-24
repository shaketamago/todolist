package com.example.todo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;


@Service
@Transactional
public class TodoServiceImpl implements TodoService {

	@Autowired
	TodoRepository repository;
	
	@Override
	public Iterable<Todo> selectAll() {
		return repository.findAll();

	}

	@Override
	public Iterable<Todo> todayList() {
		return repository.getTodayList();
	}

	@Override
	public Iterable<Todo> sortDeadLine() {
		return repository.getsortList();
	}

	@Override
	public void insertTodo(Todo todo) {
		repository.save(todo);

	}

}
