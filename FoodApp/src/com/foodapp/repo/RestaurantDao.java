// com/foodapp/repo/RestaurantDao.java
package com.foodapp.repo;

import com.foodapp.model.Restaurant;
import com.foodapp.util.Db;
import java.sql.*;

public class RestaurantDao {
    public void upsert(Restaurant r) throws SQLException {
        String sql = "REPLACE INTO restaurants (id,name,rating) VALUES (?,?,?)";
        try (Connection con = Db.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, r.getId()); ps.setString(2, r.getName()); ps.setDouble(3, r.getRating());
            ps.executeUpdate();
        }
    }
}