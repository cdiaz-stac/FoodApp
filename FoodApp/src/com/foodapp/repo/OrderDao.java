// com/foodapp/repo/OrderDao.java
package com.foodapp.repo;

import com.foodapp.model.Order;
import com.foodapp.util.Db;
import java.sql.*;

public class OrderDao {
    public void save(Order o) throws SQLException {
        String sql = "INSERT INTO orders (orderId, customerId, restaurantId, amount, status, createdAt) VALUES (?,?,?,?,?,?)";
        try (Connection con = Db.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, o.getOrderId());
            ps.setLong(2, o.getCustomer().getId());
            ps.setLong(3, o.getRestaurant().getId());
            ps.setDouble(4, o.totalAmount());
            ps.setString(5, o.getStatus().name());
            ps.setTimestamp(6, Timestamp.from(o.getCreatedAt()));
            ps.executeUpdate();
        }
    }
}