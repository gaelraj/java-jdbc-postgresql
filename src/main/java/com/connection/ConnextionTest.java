package com.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnextionTest {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "your database password here";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established!");
            conn.close();
        } catch (Exception e) {
            System.out.println("Connection failed!"+ e.getMessage());
        }
    }
}
