package com.example.expensetracker.service;

import java.util.List;

import com.example.expensetracker.model.ExpenseTracker;

public interface ExpenseTrackerService {
	
//	create expense
	public abstract ExpenseTracker createExpense(ExpenseTracker expenseTracker);
	
//	read all expenses
	public abstract List<ExpenseTracker> getAllExpenses();
	
//	read the expense by id
	public abstract  ExpenseTracker getExpense(Long expenseId);
	
//	read the expense by catagory
	public abstract List<ExpenseTracker> getExpense(String catagory);
	
//	update expense
	public abstract ExpenseTracker updateExpense(ExpenseTracker expenseTracker,Long Id);
	
//	delete expense
	public abstract void deleteExpense(Long expenseId);
		
	

}
