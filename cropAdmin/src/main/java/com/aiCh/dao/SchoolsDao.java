package com.aiCh.dao;

import com.aiCh.po.courseScheduling.Classes;
import com.aiCh.po.courseScheduling.Schools;
import com.aiCh.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SchoolsDao {

    public static ArrayList<Schools> getAll(){
        ArrayList<Schools> cls=new ArrayList<>();
        Connection conn= DBUtil.getConnection();
        String sql="select * from school";
        PreparedStatement ps=null;
        ResultSet rs=null;
        try {
            ps=conn.prepareStatement(sql);
            rs=ps.executeQuery();
            while (rs.next()){
                cls.add(new Schools(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getString(4)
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
