package com.ridvay.showcase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SqlInjection {
    public void findUser(String username) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/users", "root", "root");
        Statement stmt = conn.createStatement();
        
        // VULNERABILITY: SQL Injection via string concatenation
        String query = "SELECT * FROM users WHERE username = '" + username + "'";
        ResultSet rs = stmt.executeQuery(query);
        
        while (rs.next()) {
            System.out.println("User: " + rs.getString("email"));
        }
    }
}
