package com.aiCh.web;

import com.aiCh.po.courseScheduling.Teacher;
import com.aiCh.service.TeacherService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import com.alibaba.fastjson.*;

@WebServlet(name="Teacher",value = "/Teacher")
public class TeacherServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out= resp.getWriter();
        out.print(TeacherService.inser(req.getParameter("name"),Integer.parseInt(req.getParameter("age"))));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if(request.getParameter("par").equals("getAll")){
            getAllTeacher(response);
        }else if(request.getParameter("par").equals("selectOne")){
            selectOne(response, Integer.parseInt(request.getParameter("teacher_ID")));
        }
    }

    public void getAllTeacher(HttpServletResponse response) throws ServletException,IOException{
        PrintWriter out= response.getWriter();
        ArrayList<Teacher> al= TeacherService.getAllTeachers();
        out.print(JSON.toJSON(al));
    }

    public void selectOne(HttpServletResponse response,int i) throws ServletException,IOException{
        PrintWriter out= response.getWriter();
        out.print(JSON.toJSON(TeacherService.getAllInfo(i)));
    }
}
