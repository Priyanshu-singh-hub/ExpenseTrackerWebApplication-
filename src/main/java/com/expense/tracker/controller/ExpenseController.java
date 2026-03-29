package com.expense.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.service.ExpenseService;

@RestController
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    @PostMapping("/add")
    public String add(@RequestBody Expense e) {
        service.saveExpense(e);
        return "Saved Successfully ❤️";
    }

    @GetMapping("/all")
    public List<Expense> getAll() {
        return service.getAll();
    }

    @GetMapping("/get/{id}")
    public Expense getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PutMapping("/update/{id}")
    public Expense update(@PathVariable int id, @RequestBody Expense e) {
        return service.update(id, e);
    }
    
   

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return service.delete(id);
    }
    
    
}