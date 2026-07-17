/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.model;

import java.util.ArrayList;
import java.util.List;
import javax.ejb.Stateful;
import za.ac.tut.entity.Student;

/**
 *
 * @author User
 */
@Stateful
public class ClassListSB implements ClassListSBLocal {
    private List<Student> classList=new ArrayList<Student>();

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")

    @Override
    public void addStudent(Student student) {
        classList.add(student);
    }

    @Override
    public void removeStudent(int studNum) {
        Student studentToRemove=null;
        for(Student student: classList){
            if(student.getStudNum() ==studNum){
                studentToRemove=student;
                break;
            }
            if(studentToRemove !=null){
                classList.remove(studentToRemove);
            }
        }
        
        
    }

    @Override
    public void updateStudent(int studNum, String newSurname) {
        
        for(Student student : classList){
            if(student.getStudNum() == studNum){
                student.setSurname(newSurname);
            }
        }
        
    }

    @Override
    public Student searchStudent(int studNum) {
        for(Student student : classList){
            if(student.getStudNum() == studNum){
                return student;
            }
        }
        return null;
        
    }

    @Override
    public List<Student> displayStudents() {
        return classList;
    }
}
