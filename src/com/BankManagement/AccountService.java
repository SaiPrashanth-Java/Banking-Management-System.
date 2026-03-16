package com.BankManagement;

public class AccountService {

	    AccountDAO dao = new AccountDAO();

	    public void deposit(int id, double amount) {

	        double balance = dao.getBalance(id);

	        balance = balance + amount;

	        dao.updateBalance(id, balance);

	        System.out.println("Deposit Successful");
	    }

	    public void withdraw(int id, double amount) {

	        double balance = dao.getBalance(id);

	        if (balance >= amount) {

	            balance = balance - amount;

	            dao.updateBalance(id, balance);

	            System.out.println("Withdrawal Successful");

	        } else {

	            System.out.println("Insufficient Balance");
	        }
	    }

	    public void checkBalance(int id) {

	        double balance = dao.getBalance(id);

	        System.out.println("Balance: " + balance);
	    }
	}