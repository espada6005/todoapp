package com.example.todolist.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.todolist.entity.Todo;
import com.example.todolist.form.TodoData;
import com.example.todolist.repository.TodoRepository;
import com.example.todolist.service.TodoService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class TodoListController {
	private final TodoRepository todoRepository;
	private final TodoService todoService; // Todolist2 で追加
	// ToDo 一覧表示(Todolist で追加)

	@GetMapping("/todo")
	public ModelAndView showTodoList(ModelAndView mav) {
		mav.setViewName("todoList");
		List<Todo> todoList = todoRepository.findAll();
		mav.addObject("todoList", todoList);
		return mav;
	}

	// ToDo 入力フォーム表示(Todolist2 で追加)
	// 【処理 1 】 ToDo 一覧画面(todoList.html)で[新規追加]リンクがクリックされたとき
	@GetMapping("/todo/create")
	public ModelAndView createTodo(ModelAndView mav) {
		mav.setViewName("todoForm"); // ①
		mav.addObject("todoData", new TodoData()); // ②
		return mav;
	}

	// ToDo 追加処理(Todolist2 で追加)
	// 【処理 2 】 ToDo 入力画面(todoForm.html)で[登録]ボタンがクリックされたとき
	@PostMapping("/todo/create")
	public ModelAndView createTodo(@ModelAttribute @Validated TodoData todoData, // ③
			BindingResult result, ModelAndView mav) {
		// エラーチェック
		boolean isValid = todoService.isValid(todoData, result); // ④
		if (!result.hasErrors() && isValid) {
			// エラーなし
			Todo todo = todoData.toEntity(); // ⑤
			todoRepository.saveAndFlush(todo);
			return showTodoList(mav);
		} else {
			// エラーあり
			mav.setViewName("todoForm"); // ⑥
			//			mav.addObject("todoData", todoData);
			return mav;
		}
	}

	// ToDo 一覧へ戻る(Todolist2 で追加)
	// 【処理 3 】 ToDo 入力画面で[キャンセル登録]ボタンがクリックされたとき
	@PostMapping("/todo/cancel")
	public String cancel() {
		return "redirect:/todo";
	}
}
