package javaProject101;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mysql.cj.protocol.Resultset;

public class getuser implements DbConnection {
	
	public void getuser() {
		String query="select * from employee";
		try {
			Connection con =getConnection();
			PreparedStatement pre= con.prepareStatement(query);
			ResultSet rs=pre.executeQuery();
			
			while(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				
				System.out.println("ID:"+id);
				System.out.println("Name:"+name);
				System.out.println("--------------------");
			}
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}

}
