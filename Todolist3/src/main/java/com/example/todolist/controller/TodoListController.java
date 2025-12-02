package com.example.todolist.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.todolist.entity.Todo;
import com.example.todolist.form.TodoData;
import com.example.todolist.repository.TodoRepository;
import com.example.todolist.service.TodoService;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class TodoListController {

	private final TodoRepository todoRepository;
	private final TodoService todoService;
	private final HttpSession session;

	@GetMapping("todo")
	public ModelAndView showTodoList(ModelAndView mav) {
		mav.setViewName("todoList");
		List<Todo> todoList = todoRepository.findAll();
		mav.addObject("todoList", todoList);
		return mav;
	}

	@GetMapping("/todo/create")
	public ModelAndView createTodo(ModelAndView mav) {
		mav.setViewName("todoForm");
		mav.addObject("todoData", new TodoData());
		session.setAttribute("mode", "create");
		return mav;
	}

	@GetMapping("/todo/{id}")
	public ModelAndView todoById(@PathVariable(name = "id") int id,
			ModelAndView mav) {
		mav.setViewName("todoForm");
		Todo todo = todoRepository.findById(id).get();
		mav.addObject("todoData", todo);
		session.setAttribute("mode", "update");
		return mav;
	}

	@PostMapping("/todo/create")
	public String createTodo(
			@ModelAttribute @Validated TodoData todoData,
			BindingResult result,
			Model model) {
		boolean isValid = todoService.isValid(todoData, result);

		if (!result.hasErrors() && isValid) {
			Todo todo = todoData.toEntity();
			todoRepository.saveAndFlush(todo);
			return "redirect:/todo";
		} else {
			model.addAttribute("todoData", todoData);
			return "todoForm";
		}
	}

	@PostMapping("/todo/update")
	public String updateTodo(@ModelAttribute @Validated TodoData todoData,
			BindingResult result, Model model) {
		boolean isValid = todoService.isValid(todoData, result);
		if (!result.hasErrors() && isValid) {
			Todo todo = todoData.toEntity();
			todoRepository.saveAndFlush(todo);
			return "redirect:/todo";
		} else {
			model.addAttribute("todoData", todoData);
			return "todoForm";
		}
	}

	@PostMapping("/todo/delete")
	public String deleteTodo(@ModelAttribute TodoData todoData) {
		todoRepository.deleteById(todoData.getId());
		return "redirect:/todo";
	}

	@PostMapping("/todo/cancel")
	public String cancel() {
		return "redirect:/todo";
	}
}
