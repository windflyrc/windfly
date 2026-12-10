package com.aiCh.service;


import com.aiCh.dao.ClassesDao;
import com.aiCh.dao.TeacherDao;
import com.aiCh.po.courseScheduling.Teacher;

import java.util.ArrayList;

public class TeacherService {
    public static ArrayList<Teacher> getAllTeachers(){
        return TeacherDao.getAll();
    }

    public static int inser(String name,int age){
        int i=0;
        return TeacherDao.insert(name,age,0);
    }

    public static Teacher getAllInfo(int index){
        Teacher t=TeacherDao.selectOne(index);
        t.setClasses(ClassesDao.getClassesBy("teacher_ID",t.getTeacher_ID()));
        return t;
    }
}
