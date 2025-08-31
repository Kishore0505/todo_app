package com.example.TodoApp.Controller;

import com.example.TodoApp.Service.TodoService;
import com.example.TodoApp.model.Todo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController
{
    private final TodoService todoService;
    public TodoController(TodoService todoService) { this.todoService = todoService; }

    @GetMapping
    public List<Todo> getTodos() { return todoService.getAllTodos(); }

    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) { return todoService.saveTodo(todo); }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo updatedTodo) {
        return todoService.updateTodo(id, updatedTodo.isCompleted());
    }


    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) { todoService.deleteTodo(id); }
}
