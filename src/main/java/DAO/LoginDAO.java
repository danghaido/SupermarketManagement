package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO extends DAO {

    public LoginDAO() {
        super();
    }

    public String checkLogin(String username, String password) {
        String sql = """
            SELECT e.role
            FROM tblUser u
            JOIN tblEmployee e ON u.id = e.tblUser_id
            WHERE u.username = ? AND u.password = ?
        """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role"); 
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
