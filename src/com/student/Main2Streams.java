package com.student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2Streams {
   private static List <Student> studentList ;

    public static void main(String[] args) {
        System.out.println("Student Management System!");
        System.out.println("Welcome");
        studentList = new ArrayList<Student>();

        Student s1 = new Student("Mohini", 28, "S-21");

        s1.enrollCourse("Java");
        s1.enrollCourse("DSA");
//        s1.enrollCourse("History");
        // History will never be added as we are validating the course from the list

//        s1.printStudentInfo();
//        // to print all the student details
//        System.out.println(s1);

        Student s2 = new Student("Mayank", 30, "S-22");
        s2.enrollCourse("Java");
//        s2.printStudentInfo();
//        System.out.println(s2);

        Student s3 = new Student("SRK", 30, "S-23");
        s3.enrollCourse("DSA");
//        s3.printStudentInfo();
//        System.out.println(s3); // This will print the reference of the object

        Student s4 = new Student("Anushka", 30, "S-23");
        s4.enrollCourse("DSA");

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);

        //Here, all the default values for the object will be assigned
        //as assignment will never happen because age validation is failed

    Student result =  findStudentById("S-21");
        System.out.println("Result:  "  + result);

        sortByName();

    }

    private static void sortByNameWithoutLambdas(){
        Comparator<Student> studentNameComparator = new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getName().compareTo(o2.getName());
                //does lexicographical (alphabetical) comparison
            }
        };

        Collections.sort(studentList, studentNameComparator);
        //studentList.sort(studentNameComparator);
        System.out.println(studentList);
    }

        private static void sortByName(){
        Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

        Collections.sort(studentList, studentNameComparator);
        //studentList.sort(studentNameComparator);
        System.out.println(studentList);
    }




    public static Student findStudentById(String studentId){
        Student studentResult = null;  // Local variables are never initialised default values.
        try{
            studentResult  =  studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
                    .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
        }
        catch (RuntimeException e){
            System.err.println("Student with Id " + studentId + " not found");
        }
        return studentResult;
    }
}
