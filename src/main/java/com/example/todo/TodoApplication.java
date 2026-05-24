package com.example.todo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TodoApplication.class, args);
		//.getBean(TodoApplication.class).execute();

	}
	/*
		@Autowired
		TodoRepository repository;
		
		private void execute() {
			//登録処理
			setup();
		}
		
		private void setup() {
			//エンティティ生成
			Todo todo1 = new Todo(null, "ニンジンを買いに行く", "岩永", LocalDate.of(2026, 5, 25), LocalDate.of(2026, 5, 25));
			//登録実行
			todo1 = repository.save(todo1);
			//登録確認
			System.out.println("登録したデータは" + todo1 + "です");
		
			//エンティティ生成2
			Todo todo2 = new Todo(null, "ジャガイモを買いに行く", "岩永", LocalDate.of(2026, 5, 24),LocalDate.of( 2026, 5, 24));
			//登録実行
			todo2 = repository.save(todo2);
			//登録確認
			System.out.println("登録したデータは" + todo2 + "です");
		}
		*/



}
