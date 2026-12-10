package com.aiCh.dao;

import com.aiCh.po.courseScheduling.Teacher;
import com.aiCh.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TeacherDao {

    public static int insert(String name, int age, int totalMin) {
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = null;
        int j = 0;
        try {
            String sql = "insert into teacher values (?,?,?,?)";
            int i = conn.prepareStatement("select max(teacher_ID) from teacher").executeQuery().getInt(1) + 1;
            ps = conn.prepareStatement(sql);
            ps.setInt(1, i);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setInt(4, totalMin);
            j = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, ps, null);
        }
        return j;
    }


    public static ArrayList<Teacher> getAll() {
        ArrayList<Teacher> al = new ArrayList<Teacher>();
        String sql = "select * from Teacher";
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                al.add(
                        new Teacher(rs.getInt("teacher_ID"),
                                rs.getString("name"),
                                rs.getInt("age"),
                                rs.getInt("total_min")
                        )
                );
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, ps, rs);
        }
        return al;
    }

    public static Teacher selectOne(int index) {
        String sql = "select * from Teacher where teacher_ID=" + index;
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Teacher t = null;
        try {
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {

                t = new Teacher(rs.getInt("teacher_ID"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getInt("total_min")

                );
            }
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } finally {
            DBUtil.closeAll(conn, ps, rs);
        }
        return t;
    }

}
