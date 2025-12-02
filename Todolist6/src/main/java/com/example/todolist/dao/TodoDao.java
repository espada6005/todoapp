package com.example.todolist.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.todolist.entity.Todo;
import com.example.todolist.form.TodoQuery;

public interface TodoDao {
	// JPQL による検索
	List<Todo> findByJPQL(TodoQuery todoQuery);
	// Criteria による検索(Todolist6 で Pageable 追加)
	Page<Todo> findByCriteria(TodoQuery todoQuery, Pageable pageable);
}
