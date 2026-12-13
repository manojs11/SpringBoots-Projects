package Manoj;

import java.sql.Connection;
import java.sql.DriverManager;

public interface Dbconnection {
	default Connection getconnection(){
		try {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/user1","root","1913");
		}
		catch(Exception e){
			throw new RuntimeException("Database connection Failed");
		}
		
	}
}
