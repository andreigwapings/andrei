
/*
Student Name: Minoncia, Julius Andrei M.
Course: BS Information Technology
Activity: Java - JAVAMETHODS
Exercise: Task 3
Description: The objective of this program is to create a student grade computation system using Java methods. 
It allows the user to enter the student's information and three grades. 
The program calculates the average, determines whether the student passed or failed, and displays the equivalent letter grade. 
This activity demonstrates how methods can be used to perform calculations, process information, and display results.

 */

import java.util.Scanner;

public class GradeComputation {
    // method 1 getAverage()
    public static double getAverage(double gr1, double gr2, double gr3)
    {
        double ave = (gr1 + gr2 + gr3) / 3;
        return ave;
    }
    // method 2 getRemarks()
    public static String getRemarks(double ave)
    {
        if (ave >= 60) {
            return "Passed";
        } else {
            return "Failed";
        }
    }
        // method 3 displpayResult()
        public static void displayResult(double tempAve)
        {
            double a = tempAve;
            String remarks = getRemarks(a);
            String letterGrade = getEquiv(a);
            System.out.println("===============================");
            System.out.println("Average is " + a);
            System.out.println("Remarks: " + remarks);
            System.out.println("Letter Grade is " + letterGrade);
        }
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student Number: ");
        int studNum = input.nextInt();
        input.nextLine();
        System.out.print("Enter Student Name: ");
        String studName = input.nextLine();
        System.out.print("Enter Course: ");
        String studCourse = input.nextLine();
        System.out.print("Enter Year Level: ");
        String studYearLevel = input.nextLine();
        studInfo(studNum, studName, studCourse, studYearLevel);
        System.out.println("===============================");
        
        System.out.print("Enter grade 1: ");
        double grade1 = input.nextDouble();
        System.out.print("Enter grade 2: ");
        double grade2 = input.nextDouble();
        System.out.print("Enter grade 3: ");
        double grade3 = input.nextDouble();
        double average = getAverage(grade1, grade2, grade3);
        //getRemarks(a);
        displayResult(average);
       
        
    }
    public static String getEquiv(double grade) 
    {
        Scanner input = new Scanner(System.in);
        if (grade >= 90) {
            return "A";
        } else if (grade >= 83 && grade <= 89) {
            return "B";
        } else if (grade >= 75 && grade <= 82) {
            return "C";
        } else if (grade >= 60 && grade <= 74) {
            return "D";
        
        } else {
            return "F";
        
        }
    }
    public static void studInfo(int num, String name, String course, String yearLevel)
    {
       int a = num;
       String b = name;
       String c = course;
       String d = yearLevel;
       System.out.println("Student Number: " + a);
       System.out.println("Student Name: " + b);
         System.out.println("Course: " + c);
            System.out.println("Year Level: " + d);
    }
}