package com.aiCh.po.courseScheduling;

import java.util.ArrayList;

/**
 * 学校类
 * 用于实例化学校客户资源
 */
public class Schools {
    int school_ID;
    String name;
    int total_min;
    String remark;
    ArrayList<Classes> classes;

    public Schools(int school_ID, String name, int total_min, String remark) {
        this.school_ID = school_ID;
        this.name = name;
        this.total_min = total_min;
        this.remark = remark;
    }

    public int getSchool_ID() {
        return school_ID;
    }

    public void setSchool_ID(int school_ID) {
        this.school_ID = school_ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotal_min() {
        return total_min;
    }

    public void setTotal_min(int total_min) {
        this.total_min = total_min;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public ArrayList<Classes> getClasses() {
        return classes;
    }

    public void setClasses(ArrayList<Classes> classes) {
        this.classes = classes;
    }

    @Override
    public String toString() {
        return "Schools{" +
                "school_ID=" + school_ID +
                ", name='" + name + '\'' +
                ", total_min=" + total_min +
                ", remark='" + remark + '\'' +
                ", classes=" + classes +
                '}';
    }
}
