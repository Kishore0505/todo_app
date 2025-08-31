package com.example.TodoApp.Service;

import com.example.TodoApp.Repository.TodoRepository;
import com.example.TodoApp.model.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService
{
    private final TodoRepository todoRepository;
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo saveTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }

    public Todo updateTodo(Long id, boolean completed) {
        Todo todo = todoRepository.findById(id).orElseThrow();
        todo.setCompleted(completed);
        return todoRepository.save(todo);
    }
}
