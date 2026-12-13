package javaProject101;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateUser implements DbConnection {

    public void updateUser(int id, String name) {

        String query = "UPDATE users SET name = ? WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement pre = con.prepareStatement(query)) {

            pre.setString(1, name);
            pre.setInt(2, id);

            int result = pre.executeUpdate();

            if (result > 0) {
                System.out.println("Data has been updated successfully");
            } else {
                System.out.println("User not found");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}