package com.wipro.book.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521:XE";

    private static final String USER = "poojetha";
    private static final String PASS = "poojetha";

    public static Connection getDBConnection() {

        Connection con = null;

        try {

            Class.forName("oracle.jdbc.OracleDriver");

            con = DriverManager.getConnection(URL, USER, PASS);

            System.out.println("DB CONNECTED");

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}

