package DAO;

import java.sql.*;
import java.util.*;
import model.Transaction;

public class TransactionDAO extends DAO {

    public TransactionDAO() {
        super();
    }

    public List<Transaction> getTransactionList(int itemId, String startDate, String endDate) {
        List<Transaction> list = new ArrayList<>();

        String sql = 
            "SELECT t.id AS transactionId, t.paymentDate, t.paymentType, u.name AS customerName, " +
            "       oi.selectedQuantity AS quantity, " +
            "       (oi.selectedQuantity * i.price) AS totalMoney " +
            "FROM tblTransaction t " +
            "JOIN tblOnlineTransaction ot ON t.id = ot.id " +
            "JOIN tblOrder o ON o.onlineTransactionId = ot.id " +
            "JOIN tblOrderItem oi ON oi.orderId = o.id " +
            "JOIN tblItem i ON i.id = oi.itemId " +
            "JOIN tblCustomer c ON c.id = o.customerId " +
            "JOIN tblUser u ON u.id = c.id " +
            "WHERE i.id = ? AND t.paymentDate BETWEEN ? AND ? " +
            "UNION ALL " +
            "SELECT t.id AS transactionId, t.paymentDate, t.paymentType, u.name AS customerName, " +
            "       pi.selectedQuantity AS quantity, " +
            "       (pi.selectedQuantity * i.price) AS totalMoney " +
            "FROM tblTransaction t " +
            "JOIN tblOfflineTransaction oft ON t.id = oft.id " +
            "JOIN tblPurchasedItem pi ON pi.offlineTransactionId = oft.id " +
            "JOIN tblItem i ON i.id = pi.itemId " +
            "JOIN tblCustomer c ON c.id = oft.customerId " +
            "JOIN tblUser u ON u.id = c.id " +
            "WHERE i.id = ? AND t.paymentDate BETWEEN ? AND ? " +
            "ORDER BY paymentDate;";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ps.setString(2, startDate);
            ps.setString(3, endDate);
            ps.setInt(4, itemId);
            ps.setString(5, startDate);
            ps.setString(6, endDate);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaction tr = new Transaction();
                tr.setId(rs.getInt("transactionId"));
                tr.setPaymentDate(rs.getDate("paymentDate"));
                tr.setPaymentType(rs.getString("paymentType"));
                tr.setCustomerName(rs.getString("customerName"));
                tr.setQuantity(rs.getInt("quantity"));
                tr.setTotalPayment(rs.getFloat("totalMoney"));
                list.add(tr);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
