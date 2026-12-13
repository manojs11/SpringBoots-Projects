package Manoj;

import java.sql.Connection;

public class DbconnectionData implements Dbconnection {
	
	
	public void DbconnectionImpl() {
		try {
			Connection con= getconnection();
			
			if(con!=null) {
				System.out.println("Database connected successfully");
				
			}
			else {
				System.out.println("Database connection Failed");
			}
			
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}

	

	}

	

}
