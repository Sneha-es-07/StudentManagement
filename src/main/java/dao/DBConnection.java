package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.exceptions.SQLError;

public class DBConnection {
	
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/luminar_july",
					"root",
					"MySQL");
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
