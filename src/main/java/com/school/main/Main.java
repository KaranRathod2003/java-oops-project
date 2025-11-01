package com.school.main;

import com.school.student.Book;
import com.school.student.Student;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("KARAN", 34, 'F');

        Student student2 = new Student("HINAL", 33, 'A');
        student2.height = 3.0;
        student2.weight = 60.0;
        System.out.println(student1.toString() + "\n" + student2.toString());
        Book book1 = new Book();
        book1.bookName = "Atomic Habit";
        book1.AuthorName = "James Clear";

        System.out.println(book1.toString());

    }
}