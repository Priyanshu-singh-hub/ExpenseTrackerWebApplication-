package com.expense.tracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.expense.tracker.service.ExpenseService;

@Controller
public class ViewController {

    @Autowired
    private ExpenseService service;

    @GetMapping("/view")
    public String view(Model model) {
        model.addAttribute("expenses", service.getAll());
        return "list";
    }
}