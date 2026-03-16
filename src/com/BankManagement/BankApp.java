package com.BankManagement;




	import java.util.Scanner;

	public class BankApp {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        AccountDAO dao = new AccountDAO();
	        AccountService service = new AccountService();

	        System.out.println("1.Create Account");
	        System.out.println("2.Deposit");
	        System.out.println("3.Withdraw");
	        System.out.println("4.Check Balance");

	        int choice = sc.nextInt();

	        switch (choice) {

	            case 1:

	                System.out.print("Enter ID: ");
	                int id = sc.nextInt();

	                System.out.print("Enter Name: ");
	                String name = sc.next();

	                System.out.print("Enter Balance: ");
	                double balance = sc.nextDouble();

	                Account acc = new Account(id, name, balance);

	                dao.createAccount(acc);

	                break;

	            case 2:

	                System.out.print("Account ID: ");
	                int did = sc.nextInt();

	                System.out.print("Amount: ");
	                double damount = sc.nextDouble();

	                service.deposit(did, damount);

	                break;

	            case 3:

	                System.out.print("Account ID: ");
	                int wid = sc.nextInt();

	                System.out.print("Amount: ");
	                double wamount = sc.nextDouble();

	                service.withdraw(wid, wamount);

	                break;

	            case 4:

	                System.out.print("Account ID: ");
	                int bid = sc.nextInt();

	                service.checkBalance(bid);

	                break;
	        }
	    }
	}
