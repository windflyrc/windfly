package com.aiCh.service;

import com.aiCh.dao.ClassesDao;
import com.aiCh.po.courseScheduling.Classes;

import java.util.ArrayList;

public class ClassesService {
    public static ArrayList<Classes> getAll(){
        return ClassesDao.getAll();
    }
    public static ArrayList<Classes> getAllBy(String par,Object index){
        return ClassesDao.getClassesBy(par,index);
    }
}
