package com.BankManagement;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class AccountDAO {

	  public void createAccount(Account acc) {

	        try {

	            Connection con = DBC.getConnection();

	            PreparedStatement ps = con.prepareStatement(
	                    "insert into accounts values(?,?,?)");

	            ps.setInt(1, acc.getAccountId());
	            ps.setString(2, acc.getName());
	            ps.setDouble(3, acc.getBalance());

	            ps.executeUpdate();

	            System.out.println("Account Created Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public double getBalance(int id) {

	        double balance = 0;

	        try {

	            Connection con = DBC.getConnection();

	            PreparedStatement ps = con.prepareStatement(
	                    "select balance from accounts where account_id=?");

	            ps.setInt(1, id);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                balance = rs.getDouble("balance");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return balance;
	    }

	    public void updateBalance(int id, double balance) {

	        try {

	            Connection con = DBC.getConnection();

	            PreparedStatement ps = con.prepareStatement(
	                    "update accounts set balance=? where account_id=?");

	            ps.setDouble(1, balance);
	            ps.setInt(2, id);

	            ps.executeUpdate();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
