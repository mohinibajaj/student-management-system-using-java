package com.student;

import java.util.*;

public class Main3ComparatorAndScanner {
    private static List <Student> studentList ;

    public static void main(String[] args) {
        System.out.println("Student Management System!");
        System.out.println("Welcome");
        studentList = new ArrayList<Student>();

        //Read input from terminal/console
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Student Name....");

        //if you want to read input in String format, use next method

        String name = scanner.next();
        System.out.println("You have entered the name:  " + name);

        //if you want to read input in Integer format, use nextInt method

        System.out.println("Enter Student Age....");
        int age = scanner.nextInt();
        System.out.println("You have entered the age:  " + age);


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
