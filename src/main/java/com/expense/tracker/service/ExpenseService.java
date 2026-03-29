package com.expense.tracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.repository.ExpenseRepository;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repo;

    public Expense saveExpense(Expense e) {
        return repo.save(e);
    }

    public List<Expense> getAll() {
        return repo.findAll();
    }

    public Expense getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Expense update(int id, Expense newExpense) {
        Expense e = repo.findById(id).orElse(null);
        if (e != null) {
            e.setTitle(newExpense.getTitle());
            e.setAmount(newExpense.getAmount());
            e.setCategory(newExpense.getCategory());
            return repo.save(e);
        }
        return null;
    }

    public String delete(int id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}