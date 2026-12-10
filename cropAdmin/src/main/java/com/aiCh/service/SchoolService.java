package com.aiCh.service;

import com.aiCh.dao.ClassesDao;
import com.aiCh.dao.SchoolsDao;
import com.aiCh.po.courseScheduling.Schools;

import java.util.ArrayList;

public class SchoolService {
    public static ArrayList<Schools> getAll(){
        ArrayList<Schools> al= SchoolsDao.getAll();
        for(Schools s:al){
            s.setClasses(ClassesService.getAllBy("School_ID",s.getSchool_ID()));
        }
        return al;
    }
}
