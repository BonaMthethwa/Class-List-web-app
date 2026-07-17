/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.entity;

/**
 *
 * @author User
 */
public class Student {
    private String name;
    private String surname;
    private int studNum;

    public Student() {
    }

    public Student(String name, String surname, int studNum) {
        this.name = name;
        this.surname = surname;
        this.studNum = studNum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getStudNum() {
        return studNum;
    }

    public void setStudNum(int studNum) {
        this.studNum = studNum;
    }
    
    
    
}
