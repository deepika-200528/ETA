package net.java.expensetracker.model;

import java.sql.Date;

public class Expense {
    private int id;
    private String name;
    private String description;
    private int quantity;
    private double amount;
    private Date date;

    public Expense(int id, String name, String description, int quantity, double amount, Date date) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.amount = amount;
        this.date = date;
    }

    public Expense(String name, String description, int quantity, double amount, Date date) {
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.amount = amount;
        this.date = date;
    }

    // Getters and setters

    public int getId() {
    	return id; 
    	}

    public void setId(int id) { 
    	this.id = id;
    	}

    public String getName() {
    	return name;
    	}

    public void setName(String name) { 
    	this.name = name; 
    	}

    public String getDescription() {
    	return description;
    	}

    public void setDescription(String description) { 
    	this.description = description;
    	}

    public int getQuantity() {
    	return quantity;
    	}

    public void setQuantity(int quantity) {
    	this.quantity = quantity; 
    	}

    public double getAmount() { 
    	return amount; 
    	}

    public void setAmount(double amount) { 
    	this.amount = amount; 
    	}

    public Date getDate() { 
    	return date; 
    	}

    public void setDate(Date date) { 
    	this.date = date; 
    	}
}
