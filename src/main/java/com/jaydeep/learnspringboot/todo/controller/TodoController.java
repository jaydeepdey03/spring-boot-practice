package com.jaydeep.learnspringboot.todo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jaydeep.learnspringboot.todo.dto.TodoDTO;
import com.jaydeep.learnspringboot.todo.entity.Todo;
import com.jaydeep.learnspringboot.todo.service.TodoService;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/todo")
    public Iterable<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    @GetMapping("/todo/{id}")
    public ResponseEntity<Todo> getTodosById(@PathVariable @NonNull Long id) {
        Todo todo = todoService.getTodoById(id);
        return ResponseEntity.ok(todo);
    }

    @PostMapping("/create")
    public ResponseEntity<Todo> createTodos(@RequestBody TodoDTO entity) {
        Todo todo = todoService.createTodo(entity);
        return ResponseEntity.ok(todo);
    }

    @PutMapping("/updateComplete/{id}")
    public ResponseEntity<Todo> updateTodoCompletion(@PathVariable @NonNull Long id) {
        Todo todo = todoService.toggleTodoCompletion(id);
        return ResponseEntity.ok(todo);
    }

}
