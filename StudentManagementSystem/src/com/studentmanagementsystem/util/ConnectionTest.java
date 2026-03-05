package com.studentmanagementsystem.util;

import java.sql.Connection;   // ✅ THIS LINE WAS MISSING

public class ConnectionTest {

    public static void main(String[] args) {
        Connection con = DatabaseManager.getConnection();

        if (con != null) {
            System.out.println("Database Connected Successfully");
        } else {
            System.out.println("Connection Failed");
        }
    }
}
