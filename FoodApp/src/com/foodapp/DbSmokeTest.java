package com.foodapp;

import com.foodapp.util.Db;
import java.sql.*;

public class DbSmokeTest {
    public static void main(String[] args) {
        try (Connection con = Db.get();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name, rating FROM restaurants")) {

            while (rs.next()) {
                System.out.printf("Restaurant %d: %s (rating %.1f)%n",
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getDouble("rating"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
