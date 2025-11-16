package DAO;

import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.ItemStat;

public class ItemStatDAO extends DAO {

    public ItemStatDAO() {
        super();
    }

    public List<ItemStat> getItemStatisticsList(Date startDate, Date endDate) {
        List<ItemStat> list = new ArrayList<>();
        String sql = 
        	    "SELECT " +
        	    "    i.id, " +
        	    "    i.name, " +
        	    "    COALESCE(SUM(s.totalSaleQuantity), 0) AS totalSaleQuantity, " +
        	    "    COALESCE(SUM(s.totalRevenue), 0) AS totalRevenue " +
        	    "FROM tblItem i " +
        	    "LEFT JOIN ( " +
        	    "    SELECT " +
        	    "        it.id, " +
        	    "        SUM(oi.selectedQuantity) AS totalSaleQuantity, " +
        	    "        SUM(oi.selectedQuantity * it.price) AS totalRevenue " +
        	    "    FROM tblTransaction t " +
        	    "    JOIN tblOnlineTransaction ot ON t.id = ot.id " +
        	    "    JOIN tblOrder o ON o.onlineTransactionId = ot.id " +
        	    "    JOIN tblOrderItem oi ON oi.orderId = o.id " +
        	    "    JOIN tblItem it ON it.id = oi.itemId " +
        	    "    WHERE t.paymentDate BETWEEN ? AND ? " +
        	    "    GROUP BY it.id " +
        	    "    UNION ALL " +
        	    "    SELECT " +
        	    "        it.id, " +
        	    "        SUM(pi.selectedQuantity) AS totalSaleQuantity, " +
        	    "        SUM(pi.selectedQuantity * it.price) AS totalRevenue " +
        	    "    FROM tblTransaction t " +
        	    "    JOIN tblOfflineTransaction oft ON t.id = oft.id " +
        	    "    JOIN tblPurchasedItem pi ON pi.offlineTransactionId = oft.id " +
        	    "    JOIN tblItem it ON it.id = pi.itemId " +
        	    "    WHERE t.paymentDate BETWEEN ? AND ? " +
        	    "    GROUP BY it.id " +
        	    ") AS s ON i.id = s.id " +
        	    "GROUP BY i.id, i.name " +
        	    "ORDER BY totalRevenue DESC";


        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, startDate);
            ps.setDate(2, endDate);
            ps.setDate(3, startDate);
            ps.setDate(4, endDate);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ItemStat stat = new ItemStat();
                stat.setId(rs.getInt("id"));
                stat.setName(rs.getString("name"));
                stat.setTotalSaleQuantity(rs.getFloat("totalSaleQuantity"));
                stat.setTotalRevenue(rs.getFloat("totalRevenue"));
                list.add(stat);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
