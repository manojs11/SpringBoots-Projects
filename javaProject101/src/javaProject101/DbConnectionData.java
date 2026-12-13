package javaProject101;

import java.sql.Connection;

public class DbConnectionData implements DbConnection {

	public void dbConnectionImpl() {
		try {
			Connection con = getConnection();

			if (con != null) {
				System.out.println("Databse Connected Syuccessfully !");
			} else {
				System.out.println("Databse Connected Failed");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

}
