package com.todo.controller;

import com.todo.entity.Todo;
import com.todo.repository.TodoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
@CrossOrigin("*")
public class TodoController
{

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository){
        this.todoRepository=todoRepository;

    }

    @GetMapping
    public List<Todo> getTodos(){
        return todoRepository.findAll();
    }

    @PostMapping
    public Todo addTodo(@RequestBody Todo todo){
        return todoRepository.save(todo);
    }


    @DeleteMapping("/id")
    public void deleteTodo(@PathVariable Long id){
        todoRepository.deleteById(id);
    }

    @PutMapping("/id")
    public Todo updateTodo  (@PathVariable Long id, @RequestBody Todo updatedTodo ){
        Todo todo=todoRepository.findById(id).orElseThrow();
        todo.setTitle(updatedTodo.getTitle());
        todo.setCompleted(updatedTodo.isCompleted());
        return todoRepository.save(todo);

    }


}
