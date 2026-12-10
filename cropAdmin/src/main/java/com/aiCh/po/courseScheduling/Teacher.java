package com.aiCh.po.courseScheduling;

import java.util.ArrayList;

public class Teacher {
    int teacher_ID;
    String name;
    int age;
    int total_min;
    ArrayList<Classes> classes;

    public Teacher(int teacher_ID, String name, int age, int total_min) {
        this.teacher_ID = teacher_ID;
        this.name = name;
        this.age = age;
        this.total_min = total_min;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "teacher_ID=" + teacher_ID +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", total_min=" + total_min +
                '}';
    }

    public int getTeacher_ID() {
        return teacher_ID;
    }

    public void setTeacher_ID(int teacher_ID) {
        this.teacher_ID = teacher_ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getTotal_min() {
        return total_min;
    }

    public void setTotal_min(int total_min) {
        this.total_min = total_min;
    }

    public ArrayList<Classes> getClasses() {
        return classes;
    }

    public void setClasses(ArrayList<Classes> classes) {
        this.classes = classes;
    }
}
