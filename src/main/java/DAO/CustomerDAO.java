package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Customer;

public class CustomerDAO extends DAO{
    public CustomerDAO() {
        super();
    }

    public boolean addNewCustomer(Customer customer) {
        boolean result = false;
        String sqlUser = "INSERT INTO tblUser (username, password, name, dob, address) VALUES (?, ?, ?, ?, ?)";
        String sqlCustomer = "INSERT INTO tblCustomer (id, memberLevel, points) VALUES (?, ?, ?)";
        String checkSql = "SELECT COUNT(*) FROM tblUser WHERE username = ?";

        try {
            con.setAutoCommit(false);
            
            try(PreparedStatement psCheck = con.prepareStatement(checkSql)) {
            	psCheck.setString(1, customer.getUsername());
            	ResultSet rs = psCheck.executeQuery();
            	if(rs.next() && rs.getInt(1) > 0) {
            		System.out.println("Username already existed!");
            		return false;
            	}
            }

            PreparedStatement psUser = con.prepareStatement(sqlUser, PreparedStatement.RETURN_GENERATED_KEYS);
            psUser.setString(1, customer.getUsername());
            psUser.setString(2, customer.getPassword());
            psUser.setString(3, customer.getName());
            if (customer.getDob() != null)
                psUser.setDate(4, new java.sql.Date(customer.getDob().getTime()));
            else
                psUser.setNull(4, java.sql.Types.DATE);
            psUser.setString(5, customer.getAddress());
            psUser.executeUpdate();

            ResultSet rs = psUser.getGeneratedKeys();
            if (rs.next()) {
                int userId = rs.getInt(1);

                PreparedStatement psCus = con.prepareStatement(sqlCustomer);
                psCus.setInt(1, userId);
                psCus.setInt(2, customer.getMemberLevel());
                psCus.setInt(3, customer.getPoints());
                psCus.executeUpdate();

                result = true;
            }

            con.commit();
            con.setAutoCommit(true);
        } catch (SQLException e) {
            try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        }

        return result;
    }

}
