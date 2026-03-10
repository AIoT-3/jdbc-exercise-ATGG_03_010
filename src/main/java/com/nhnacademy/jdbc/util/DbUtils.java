package com.nhnacademy.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtils {
    public DbUtils(){
        throw new IllegalStateException("Utility class");
    }

    public static Connection getConnection() {
        Connection connection = null;
        try {
            //todo connection.                       // 외부망 사용할 때는 s4.java21.net 그 외는 10.116.64.14 사용
            connection = DriverManager.getConnection("jdbc:mysql://s4.java21.net:13306/nhn_academy_10","nhn_academy_10","hrEgIX$fTXw6kJR&");
        } catch (SQLException e) {                                                 //포트번호 hostname          username
            throw new RuntimeException(e);
        }
        return connection;
    }
}