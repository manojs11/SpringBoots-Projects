package javaProject101;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public interface DbConnection {

	default Connection getConnection() {
		try {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "1913");

		} catch (SQLException e) {

			throw new RuntimeException("Database connection Failed");
		}

	}

}
