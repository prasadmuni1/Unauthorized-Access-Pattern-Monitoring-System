package com.security.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/MAX","root","Kasi123###");
            
  
            
            System.out.println("Connected Database Successfully");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}