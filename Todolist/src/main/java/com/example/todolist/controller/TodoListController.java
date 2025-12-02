package com.example.todolist.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.todolist.entity.Todo;
import com.example.todolist.repository.TodoRepository;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class TodoListController {

	private final TodoRepository todoRepository;

	@GetMapping("todo")
	public ModelAndView showTodoList(ModelAndView mav) {
		mav.setViewName("todoList");
		List<Todo> todoList = todoRepository.findAll();
		mav.addObject("todoList", todoList);
		return mav;
	}
}
