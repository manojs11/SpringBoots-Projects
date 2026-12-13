package javaProject101;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SaveUser implements DbConnection {

	public void userSave(int id, String name, String query) {

		try {

			Connection con = getConnection();

			PreparedStatement pre = con.prepareStatement(query);

			pre.setInt(1, id);
			pre.setString(2, name);

			int result = pre.executeUpdate();

			if (result > 0) {
				System.out.println("Data as been saved Successfully");
			}
			else {
				throw new RuntimeException("Data as been not saved");
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}

}
