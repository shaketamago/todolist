package com.example.todo.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.todo.entity.Todo;
import com.example.todo.form.TodoForm;
import com.example.todo.service.TodoService;

@Controller
public class TodoController {
	@Autowired
	TodoService service;
	
	//TOP画面
	@GetMapping("/")
	public String top(Model model){
		model.addAttribute("todoList", service.selectAll());
		return "index";
	}
	
	//期限が今日のデータを取得
	@GetMapping("/today")
	public String today(Model model) {
		model.addAttribute("todoList", service.todayList());
		return "index";
	}
	
	//期限が近い順にデータを並び変え
	@GetMapping("/sort")
	public String sort(Model model) {
		model.addAttribute("todoList", service.sortDeadLine());
		return "index";
	}
	
	//新規登録画面
	@GetMapping("/insert")
	public String insert(Model model) {
		model.addAttribute("todoForm", new TodoForm());
		return "insert";
	}
	
	@PostMapping("/create")
	public String create(@Validated TodoForm todoForm, BindingResult result,
			Model model, RedirectAttributes redirectAttributes) {
		if(result.hasErrors()) {
			return "insert";
		}
	    Todo todo = new Todo();
	    todo.setContent(todoForm.getContent());
	    todo.setUser(todoForm.getUser());
	    todo.setDeadLine(todoForm.getDeadLine());
	    todo.setCreatedAt(LocalDate.now());
	    service.insertTodo(todo);
	    redirectAttributes.addFlashAttribute("complete", "登録が完了しました");
	    
	    return "redirect:/";
	}


}
