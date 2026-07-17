/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.model;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entity.Student;

/**
 *
 * @author User
 */
@Local
public interface ClassListSBLocal {
   public void addStudent(Student student);
   public void removeStudent(int studNum);
   public void updateStudent(int studNum, String newSurname);
   public Student searchStudent(int studNum);
   public List<Student> displayStudents();
   
}
