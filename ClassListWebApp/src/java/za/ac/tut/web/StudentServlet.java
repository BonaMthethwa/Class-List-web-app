/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import za.ac.tut.entity.Student;
import za.ac.tut.model.ClassListSBLocal;

/**
 *
 * @author User
 */
public class StudentServlet extends HttpServlet {
@EJB ClassListSBLocal cls;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        String op=request.getParameter("op");
        String url="index.html";
        
        
        if(op.equals("add")){
            String name=request.getParameter("name");
            String surname=request.getParameter("surname");
            int studNum=Integer.parseInt(request.getParameter("studNum")); 
            Student student=createStudent(name, surname, studNum);
            cls.addStudent(student);
            request.setAttribute("name", name);
            request.setAttribute("surname", surname);
            request.setAttribute("studNum", studNum);
            
            url="addedStudent.jsp";
        }
        
    }
   
   private Student createStudent(String name, String surname, int studNum){
       Student student=new Student();
       student.setName(name);
       student.setSurname(surname);
       student.setStudNum(studNum);
        return student;
       
   }     
    
}
