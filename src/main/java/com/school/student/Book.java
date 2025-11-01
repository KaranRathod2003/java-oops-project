package com.school.student;

 public class Book extends LibraryItem{
     public String bookName;
     @Override
     void displayBook() {
         System.out.println("Book" + bookName );
     }
     public String toString(){
         return "Book Name : '" + bookName  +'\'';
     }
 }
