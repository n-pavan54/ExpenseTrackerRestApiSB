package com.example.expensetracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.expensetracker.model.ExpenseTracker;
import com.example.expensetracker.service.ExpenseTrackerService;

@RestController
@RequestMapping("/expense")
public class ExpenseController {
	@Autowired
	ExpenseTrackerService expenseTrackerService;
	
	
	@GetMapping("/getexpense/{expenseId}")
	ExpenseTracker getExpense(@PathVariable Long expenseId) {
		return expenseTrackerService.getExpense(expenseId);
	}
	
	@GetMapping("/getexpense/cat/{catagory}")
	List<ExpenseTracker> getExpense(@PathVariable String catagory) {
		return (List<ExpenseTracker>) expenseTrackerService.getExpense(catagory);
	}
	
	
	@GetMapping("/getexpenses")
	List<ExpenseTracker>getAllExpenses(){
		return expenseTrackerService.getAllExpenses();
		
	}
	
	@GetMapping("/hello")
	String hello123() {
		return "SpringBoot is Esay When you understand core java";
	}
	
	@DeleteMapping("/del/{expenseId}")
	String deleteExpense(@PathVariable Long expenseId){
		expenseTrackerService.deleteExpense(expenseId);
		return "Expense with Id "+ expenseId+" Deleted sucessfully";
		
	}
	@PutMapping("/update/{expenseId}")
	ExpenseTracker updateExpense(@PathVariable Long expenseId,@RequestBody ExpenseTracker expenseTracker) {
//		ExpenseTracker dbExpenseTracker=getExpense(expenseId);
		return expenseTrackerService.updateExpense(expenseTracker, expenseId);
	}
	
	@PostMapping("/create")
	public ExpenseTracker createExpense(@RequestBody ExpenseTracker expenseTracker) {
//	    System.out.println("===== DEBUG =====");
//	    System.out.println("Title: " + expenseTracker.getTitle());
//	    System.out.println("Amount: " + expenseTracker.getAmount());
//	    System.out.println("=================");
	    return expenseTrackerService.createExpense(expenseTracker);
	}


}
