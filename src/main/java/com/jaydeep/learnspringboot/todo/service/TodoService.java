package com.jaydeep.learnspringboot.todo.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.jaydeep.learnspringboot.todo.dto.TodoDTO;
import com.jaydeep.learnspringboot.todo.entity.Todo;
import com.jaydeep.learnspringboot.todo.repository.TodoRepository;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public Iterable<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo getTodoById(@NonNull Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Todo with id " + id + " not found"));
    }

    public Todo createTodo(TodoDTO dto) {

        Todo todo = new Todo(
                dto.getTitle(),
                dto.getDescription(),
                false);

        return todoRepository.save(todo);
    }

    public Todo toggleTodoCompletion(@NonNull Long id) {

        Todo todo = getTodoById(id);

        todo.setCompleted(!todo.isCompleted());

        return todoRepository.save(todo);
    }
}