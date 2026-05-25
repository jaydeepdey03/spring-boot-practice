package com.jaydeep.learnspringboot.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jaydeep.learnspringboot.todo.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
