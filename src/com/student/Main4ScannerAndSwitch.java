package com.student;

import java.util.*;

public class Main4ScannerAndSwitch {
    private static List<Student> studentList;
    private static Scanner scanner;

    public static void main(String[] args) {
        System.out.println("Student Management System!");
        System.out.println("Welcome");
        studentList = new ArrayList<Student>();

        scanner = new Scanner(System.in);

        while (true) {
            System.out.println("-------------------------------**************------------------------");
            System.out.println("*********** WELCOME ***************");
            System.out.println("Select an option");
            System.out.println("1. Register a Student");
            System.out.println("2. Find Student with studentId");
            System.out.println("3. Print all student information");
            System.out.println("4. List Student Information in Sorted Order");
            System.out.println("5. Exit");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    enrollStudent(scanner);
                    break;
//
                case 2:
                    findStudentById(scanner);
                    break;

                case 3:
                    printAllStudentData();
                    break;

                case 4:
                    sortByName();

                    break;

                case 5:
                    exit();

                    break;

                default:
                    System.out.println("Invalid Option Selected!!!... Enter between 1 to 5");
            }
        }

    }

    private static void exit(){
        System.out.println("Good bye !!!!!");

        System.exit(0);

    }

    private  static  void printAllStudentData(){

        if (studentList.size() > 0) {
            System.out.println("Printing all the students data");
            for (Student student: studentList){
                student.printStudentInfo();
            }

        }

        else{
            System.err.println("Student list is Empty as of now !!!! No student record found");
        }

    }

    private static void enrollStudent(Scanner scanner2) {

        System.out.println("Enter Student Name");
        String studentName = scanner2.next();

        System.out.println("Enter Student Age");
        int studentAge = scanner2.nextInt();

        System.out.println("Enter Student Id");
        String studentId = scanner2.next();

        Student newStudent = new Student(studentName, studentAge, studentId);

        studentList.add(newStudent);
        System.out.println(studentName + " has been added to the student list");

        while (true){
            System.out.println("Enter the course to be enrolled or Type DONE to exit");
            String courseName = scanner2.next();

            if(courseName.equalsIgnoreCase("DONE")){
                break;
            }
            newStudent.enrollCourse(courseName);
        }
       newStudent.printStudentInfo();
    }

    private static void sortByNameWithoutLambdas() {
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

    private static void sortByName()
    {
        Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

        Collections.sort(studentList, studentNameComparator);
        //studentList.sort(studentNameComparator);
      printAllStudentData();
    }


    public static Student findStudentById(String studentId) {
        Student studentResult = null;  // Local variables are never initialised default values.
        try {
            studentResult = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
                    .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
        } catch (RuntimeException e) {
            System.err.println("Student with Id " + studentId + " not found");
        }
        return studentResult;
    }

    public static void findStudentById(Scanner scanner3) {
        Student studentFound = null;  // Local variables are never initialised default values.

        System.out.println("Enter the student Id");
                String studentId = scanner3.next();

        try {
            studentFound = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
                    .orElseThrow(() -> new RuntimeException("Student not found: " + studentId));
        } catch (RuntimeException e) {
            System.err.println("Student with Id " + studentId + " not found");
        }

        assert studentFound != null;
        studentFound.printStudentInfo();
    }
}
