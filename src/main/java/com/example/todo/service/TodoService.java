package com.example.todo.service;

import com.example.todo.entity.Todo;

public interface TodoService {
	//Todo情報を全件取得
	Iterable<Todo> selectAll();
	
	//今日が期限のTodo情報を取得
	Iterable<Todo> todayList();
	
	// 期限が近い順で取得
    Iterable<Todo> sortDeadLine();
	
	//Todoを登録
	void insertTodo(Todo todo);
	


}
