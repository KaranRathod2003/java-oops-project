package com.school.student;

public class Person {
    public double height;
    public double weight;

    public double BmiCalculator(){
        return weight * Math.pow(height, 2.0);
    }
}
