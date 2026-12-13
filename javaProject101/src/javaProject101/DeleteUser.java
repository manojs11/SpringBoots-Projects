package javaProject101;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteUser implements DbConnection {

    public void deleteUser(int id) {

        String query = "DELETE FROM users WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement pre = con.prepareStatement(query)) {

            pre.setInt(1, id);

            int result = pre.executeUpdate();

            if (result > 0) {
                System.out.println("Data has been deleted successfully");
            } else {
                System.out.println("User not found");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}