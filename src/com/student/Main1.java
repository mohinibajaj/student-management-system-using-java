package com.student;

public class Main1 {
    public static void main(String[] args) {
        System.out.println("Student Management System!");
        System.out.println("Welcome");
        Student s1 = new Student("Mohini", 28, "S-21");

        s1.enrollCourse("Java");
        s1.enrollCourse("DSA");
//        s1.enrollCourse("History");
        // History will never be added as we are validating the course from the list

        s1.printStudentInfo();
        // to print all the student details
        System.out.println(s1);

        Student s2 = new Student("Test", 30, "S-22");
        s2.enrollCourse("Java");
        s2.printStudentInfo();
        System.out.println(s2);

        Student s3 = new Student("SRK", 30, "S-23");
        s3.enrollCourse("DSA");
        s3.printStudentInfo();
//        System.out.println(s3); // This will print the reference of the object


        //Here, all the default values for the object will be assigned
        //as assignment will never happen because age validation is failed
    }
}
