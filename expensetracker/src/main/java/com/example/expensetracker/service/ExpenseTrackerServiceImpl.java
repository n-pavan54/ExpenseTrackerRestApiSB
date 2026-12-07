package com.example.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.expensetracker.model.ExpenseTracker;
import com.example.expensetracker.repo.ExpenseTrackerRepo;

@Service
public class ExpenseTrackerServiceImpl implements ExpenseTrackerService{
	
	@Autowired
	ExpenseTrackerRepo expenseTrackerRepo;

	@Override
	public ExpenseTracker createExpense(ExpenseTracker expenseTracker) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.save(expenseTracker);
	}

	@Override
	public List<ExpenseTracker> getAllExpenses() {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.findAll();
	}

	@Override
	public ExpenseTracker getExpense(Long expenseId) {
		// TODO Auto-generated method stub
		return expenseTrackerRepo.findById(expenseId).get();
	}

	@Override
	public List<ExpenseTracker> getExpense(String catagory) {
		// TODO Auto-generated method stub
     	return (List<ExpenseTracker>) expenseTrackerRepo.findByCatagory(catagory);

	}

	@Override
	public ExpenseTracker updateExpense(ExpenseTracker expenseTracker, Long expenseId) {
		
		ExpenseTracker dbexpenseTracker= getExpense(expenseId);
		dbexpenseTracker.setAmount(expenseTracker.getAmount());
		dbexpenseTracker.setCatagory(expenseTracker.getCatagory());
		dbexpenseTracker.setDescription(expenseTracker.getDescription());
		dbexpenseTracker.setExpensedate(expenseTracker.getExpensedate());
		dbexpenseTracker.setLocation(expenseTracker.getLocation());
		dbexpenseTracker.setMerchantName(expenseTracker.getMerchantName());
		dbexpenseTracker.setPaymentmode(expenseTracker.getPaymentmode());
		dbexpenseTracker.setTitle(expenseTracker.getTitle());
		return expenseTrackerRepo.save(dbexpenseTracker);
	}

	@Override
	public void deleteExpense(Long expenseId) {
		 expenseTrackerRepo.deleteById(expenseId);
		// TODO Auto-generated method stub
		
	}
	

}
