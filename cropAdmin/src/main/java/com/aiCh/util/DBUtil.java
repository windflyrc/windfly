package com.aiCh.util;

import java.sql.*;

public class DBUtil {
    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    public static Connection getConnection(){
        Connection conn=null;
        try {
            conn= DriverManager.getConnection(
                    "jdbc:sqlite:E:/program/java/cropAdmin/src/dataBase/foo.db");
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return conn;
    }

    public static void closeAll(Connection conn, PreparedStatement ps, ResultSet rs){
        try{
            if(rs !=null){
                rs.close();
            }
            if(ps !=null){
                ps.close();
            }
            if(conn !=null){
                conn.close();
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }


    }
}
