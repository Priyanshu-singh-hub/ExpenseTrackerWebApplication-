package com.expense.tracker.entity;

import jakarta.persistence.*;

@Entity
public class Expense {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int id;

    private String title;
    private double amount;
    private String category;

    // Getter & Setter for ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter & Setter for Title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter & Setter for Amount
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    // 🔥 IMPORTANT (THIS IS YOUR ERROR)
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}