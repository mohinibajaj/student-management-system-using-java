package com.student;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

    //Imutuable in nature
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getStudentId() {
        return studentId;
    }

    public List<String> getCourses() {
        return courses;
    }

    private String name;
    private int age;
    private String studentId;
    private List<String> courses;

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", studentId='" + studentId + '\'' +
                ", courses=" + courses +
                '}';
    }

    public Student(String name, int age, String studentId) {
        super();
        courses = new ArrayList<String>();

        //before we intialise the instance variables, we can perform validations using encapsulation
        if (validateAge(age) && validateName(name) & validateStudentId(studentId)) {
            this.name = name;
            this.age = age;
            this.studentId = studentId;
            // Initilisation of courses
        }
    }

    public void enrollCourse(String course) {

        if (!validateCourseName(course)) {
            return;
        }

        if (courses.contains(course)) {
            System.err.println("Student is already enrolled to this " + course + " course");
            return;
        }

        courses.add(course);
        System.out.println("Student is enrolled to this " + course + " course successfully");
        System.out.println("Current courses: " + courses);
    }


    public void printStudentInfo() {

        System.out.println("*************** Student Information ***************** ");
        System.out.println("Student name is: " + name);
        System.out.println("Student Id is: " + studentId);
        System.out.println("Student age is: " + age);
        System.out.println("Enrolled for: " + courses);

    }

    //Validation Methods
    public boolean validateAge(int age) {

        if (age >= 19 && age < 35) {
            return true;

        } else {
            System.err.println("Student age should be between 19 to 35");
            return false;
        }
    }

    public boolean validateName(String name) {

        String nameRegex = "^[a-zA-Z\\s]+$";
        Pattern namePattern = Pattern.compile(nameRegex);
        Matcher nameMatcher = namePattern.matcher(name);

        if (nameMatcher.matches()) {
            return true;
        } else {
            System.err.println("Invalid name ||| Please enter alphabets only");
            return false;
        }
    }

    public boolean validateStudentId(String studentId) {
        String studentIdRegex = "S-[0-9]+$"; // S-123
        Pattern studentIdPattern = Pattern.compile(studentIdRegex);
        Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
        if (studentIdMatcher.matches()) {
            return true;
        } else {
            System.err.println("Invalid StudentID !!! Use the format : eg : S-123");
            return false;
        }
    }

    public boolean validateCourseName(String course){
        if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA")
        || course.equalsIgnoreCase("DevOps") || course.equalsIgnoreCase("SDET") )
        {
            return true;
        }
        else {
            System.err.println("Invalid Course Name !!! Please select courses from list [Java, DSA]");
            return  false;
        }
    }


}


