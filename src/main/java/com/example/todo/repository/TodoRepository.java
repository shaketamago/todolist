package com.example.todo.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.todo.entity.Todo;

public interface TodoRepository extends CrudRepository<Todo, Integer> {
	
	//期限が今日のデータを取得
	@Query("SELECT * FROM todo WHERE deadline = CURRENT_DATE")
	Iterable<Todo> getTodayList();
	
	//期限が近い順にデータを並び変え
	@Query("SELECT * FROM todo ORDER BY deadline")
	Iterable<Todo> getsortList();
	


}
