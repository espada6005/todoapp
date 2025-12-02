package com.example.todolist.form;

import java.sql.Date;

import com.example.todolist.entity.Todo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TodoData {

	private Integer id;

	@NotBlank
	private String title;

	@NotNull
	private Integer importance;

	@Min(value = 0)
	private Integer urgency;

	private String deadline;

	private String done;

	public Todo toEntity() {
		Todo todo = new Todo();
		todo.setId(id);
		todo.setTitle(title);
		todo.setImportance(importance);
		todo.setUrgency(urgency);
		todo.setDeadline(Date.valueOf(deadline));
		todo.setDone(done);
		return todo;
	}
}
