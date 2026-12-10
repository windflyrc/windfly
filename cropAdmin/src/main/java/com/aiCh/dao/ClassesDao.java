package com.aiCh.dao;

import com.aiCh.po.courseScheduling.Classes;
import com.aiCh.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClassesDao {
    public static ArrayList<Classes> getAll(){
        ArrayList<Classes> cls=new ArrayList<>();
        Connection conn= DBUtil.getConnection();
        String sql="select * from class";
        PreparedStatement ps=null;
        ResultSet rs=null;
        try {
            ps=conn.prepareStatement(sql);
            rs=ps.executeQuery();
            while (rs.next()){
                cls.add(new Classes(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getInt(4),
                        rs.getInt(5),
                        rs.getInt(6)
                ));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            DBUtil.closeAll(conn,ps,rs);
        }
        return cls;
    }

    public static ArrayList<Classes> getClassesBy(String par,Object index){
        ArrayList<Classes> cls=new ArrayList<>();
        Connection conn= DBUtil.getConnection();
        String sql="select * from class where "+par+"=?";
        PreparedStatement ps=null;
        ResultSet rs=null;
        try {
            ps=conn.prepareStatement(sql);
            ps.setObject(1,index);
            rs=ps.executeQuery();
            while (rs.next()){
                cls.add(new Classes(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getInt(4),
                        rs.getInt(5),
                        rs.getInt(6)
                ));
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally {
            DBUtil.closeAll(conn,ps,rs);
        }
        return cls;
    }
}
