// com/foodapp/util/Db.java
package com.foodapp.util;

import java.sql.*;

public class Db {
    private static final String URL = "jdbc:mysql://localhost:3306/foodapp";
    private static final String USER = "fooduser";
    private static final String PASS = "foodpass";

    static {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { throw new RuntimeException(e); }
    }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
