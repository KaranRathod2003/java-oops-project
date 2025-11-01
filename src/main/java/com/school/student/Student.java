package com.school.student;

public class Student extends Person {
    private String name;
    private int rollNo;
    private char division;


    // constructor
    public Student(String name, int rollNo, char division){
        this.name = name;
        this.rollNo = rollNo;
        this.division = division;
    }
    // encapsulation

    public String getName(){
        return name;
    }
    public  void setName(String name){
        this.name = name;
    }

    public int getRollNo(){
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;
    }

    public char getDivision(){
        return division;
    }
    public void setDivision(char division){
        this.division = division;
    }

    // display student
    public String toString(){
        return "Name : " + name +
                ", RollNo : " + rollNo  +
                ", Division : " + division +
                ", Bmi : " + BmiCalculator();
    }




}
