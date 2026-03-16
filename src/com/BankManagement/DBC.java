package com.BankManagement;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBC {
	public static Connection getConnection() {

		Connection con = null;

		try {

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankdb", "root", "root");

		} catch (Exception e) {
			e.printStackTrace();
		}

		return con;
	}
}
