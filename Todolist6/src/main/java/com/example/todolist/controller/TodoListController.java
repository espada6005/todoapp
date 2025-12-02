package com.example.todolist.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.todolist.dao.TodoDaoImpl;
import com.example.todolist.entity.Todo;
import com.example.todolist.form.TodoData;
import com.example.todolist.form.TodoQuery;
import com.example.todolist.repository.TodoRepository;
import com.example.todolist.service.TodoService;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TodoListController {
	private final TodoRepository todoRepository;
	private final TodoService todoService; // Todolist2 で追加
	private final HttpSession session;

	// Todolist5 で追加
	@PersistenceContext // ①
	private EntityManager entityManager;
	TodoDaoImpl todoDaoImpl;

	@PostConstruct // ③
	public void init() {
		todoDaoImpl = new TodoDaoImpl(entityManager);
	}

	// ToDo 一覧表示(Todolist で追加)

	@GetMapping("/todo")
	public ModelAndView showTodoList(ModelAndView mav,
			@PageableDefault(page = 0, size = 5, sort = "id") Pageable pageable) {// ①
		mav.setViewName("todoList");
		Page<Todo> todoPage = todoRepository.findAll(pageable);
		mav.addObject("todoQuery", new TodoQuery());
		mav.addObject("todoPage", todoPage); // ②
		mav.addObject("todoList", todoPage.getContent()); // ③
		session.setAttribute("todoQuery", new TodoQuery()); // ④
		return mav;
	}

	@PostMapping("/todo/query")
	public ModelAndView queryTodo(@ModelAttribute TodoQuery todoQuery,
			BindingResult result, ModelAndView mav,
			@PageableDefault(page = 0, size = 5) Pageable pageable) { //➀
		mav.setViewName("todoList");
		Page<Todo> todoPage = null; // ②
		if (todoService.isValid(todoQuery, result)) {
			// エラーがなければ検索
			todoPage = todoDaoImpl.findByCriteria(todoQuery, pageable); // ③
			// 入力された検索条件を session に保存
			session.setAttribute("todoQuery", todoQuery); // ④
			mav.addObject("todoPage", todoPage); // ⑤
			mav.addObject("todoList", todoPage.getContent()); // ⑥
		} else {
			// エラーがあった場合検索
			mav.addObject("todoPage", null); // ⑤’
			mav.addObject("todoList", null); // ⑥’
		}
		return mav;
	}

	@GetMapping("/todo/query")
	public ModelAndView queryTodo(@PageableDefault(page = 0, size = 5) Pageable pageable, ModelAndView mav) {
		mav.setViewName("todoList");
		// session に保存されている条件で検索
		TodoQuery todoQuery = (TodoQuery) session.getAttribute("todoQuery");
		Page<Todo> todoPage = todoDaoImpl.findByCriteria(todoQuery, pageable);
		mav.addObject("todoQuery", todoQuery); // 検索条件表示用
		mav.addObject("todoPage", todoPage); // page 情報
		mav.addObject("todoList", todoPage.getContent()); // 検索結果
		return mav;
	}

	// ToDo 入力フォーム表示(Todolist2 で追加)
	// 【処理 1 】 ToDo 一覧画面(todoList.html)で[新規追加]リンクがクリックされたとき
	//	@GetMapping("/todo/create")
	//	public ModelAndView createTodo(ModelAndView mav) {
	//		mav.setViewName("todoForm"); // ①
	//		mav.addObject("todoData", new TodoData()); // ②
	//		session.setAttribute("mode", "create"); // ③
	//		return mav;
	//	}

	@PostMapping("/todo/create/form")
	public ModelAndView createTodo(ModelAndView mav) {
		mav.setViewName("todoForm"); // ①
		mav.addObject("todoData", new TodoData()); // ②
		session.setAttribute("mode", "create"); // ③
		return mav;
	}

	// ToDo 追加処理(Todolist2 で追加)
	// 【処理 2 】 ToDo 入力画面(todoForm.html)で[登録]ボタンがクリックされたとき
	// ToDo 追加処理(Todolist2 で追加したものを Todolist3 で改善)
	@PostMapping("/todo/create")
	public String createTodo(@ModelAttribute @Validated TodoData todoData, BindingResult result, Model model) {
		// エラーチェック
		boolean isValid = todoService.isValid(todoData, result);
		if (!result.hasErrors() && isValid) {
			// エラーなし
			Todo todo = todoData.toEntity();
			todoRepository.saveAndFlush(todo);
			return "redirect:/todo";
		} else {
			// エラーあり
			// model.addAttribute("todoData", todoData);
			return "todoForm";
		}
	}

	// ToDo 一覧へ戻る(Todolist2 で追加)
	// 【処理 3 】 ToDo 入力画面で[キャンセル登録]ボタンがクリックされたとき
	@PostMapping("/todo/cancel")
	public String cancel() {
		return "redirect:/todo";
	}

	@GetMapping("/todo/{id}")
	public ModelAndView todoById(@PathVariable(name = "id") int id, ModelAndView mv) {
		mv.setViewName("todoForm");
		Todo todo = todoRepository.findById(id).get(); // ①
		mv.addObject("todoData", todo); // ※ b
		session.setAttribute("mode", "update"); // ②
		return mv;
	}

	@PostMapping("/todo/update")
	public String updateTodo(@ModelAttribute @Validated TodoData todoData, BindingResult result, Model model) {
		// エラーチェック
		boolean isValid = todoService.isValid(todoData, result);
		if (!result.hasErrors() && isValid) {
			// エラーなし
			Todo todo = todoData.toEntity();
			todoRepository.saveAndFlush(todo); // ①
			return "redirect:/todo";
		} else {
			// エラーあり
			// model.addAttribute("todoData", todoData);
			return "todoForm";
		}
	}

	@PostMapping("/todo/delete")
	public String deleteTodo(@ModelAttribute TodoData todoData) {
		todoRepository.deleteById(todoData.getId());
		return "redirect:/todo";
	}

}
