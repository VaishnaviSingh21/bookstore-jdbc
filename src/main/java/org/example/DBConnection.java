package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            String url = "jdbc:mysql://localhost:3306/bookstore";
            String username = "root";
            String password = "";

            Connection con =
                    DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully");

            return con;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}