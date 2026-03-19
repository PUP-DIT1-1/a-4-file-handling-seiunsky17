
package com.example.Filehandling;
import java.io.File;
import java.util.Scanner;
public class Record {
    
    static final String FILE_NAME = "records.txt";
    static final String TXT_HEADER = "Name||Midterm||Finals";
    
    static Scanner scan=new Scanner(System.in);
    static String [][]students=new String[10][3];
    static int count=0;
    
    public static void main(String[] args) {
        System.out.println("\n ---Student Record System---");
        
        while(true){
            displayMenu();
            System.out.print("\n Enter choice: ");
            String choice=scan.nextLine().trim();
            
            switch(choice){
                case "1" -> addStudents();
                case "2" -> gradesAverage();
                case "3" -> sortGrades();
                case "4" -> searchStudents();
                //case "5" -> //updateStudent();  
                //case "6" -> //deleteStudent();
                case "7" -> {
                   return;
                }
                default -> System.out.println(" Invalid input! Please try again.");
            }
 
        }
    }
    //Display menu
    static void displayMenu(){
        System.out.println("  \n  1. Add students");
        System.out.println("  2. General Weighted Average");
        System.out.println("  3. Sorts Grades");
        System.out.println("  4. Search for a student");
        System.out.println("  5. Exit");
    }
    //Enter Credentials
    static void addStudents(){
        if(count >=10){
            System.out.println("Cannot add more students");
            return;
        }
        System.out.print("\nEnter a student: ");
        String name=scan.nextLine();
        
        double midterms=readGrade("Enter midterm grade: ");
        double finals=readGrade("Enter final grade: ");
        
        students[count][0]=name;
        students[count][1]=String.format("%.2f", midterms);
        students[count][1]=String.format("%.2f", finals);
        count++;
    }
    static double readGrade(String prompt){
        while(true){
            System.out.print(prompt);
            try{
                double grade=Double.parseDouble(scan.nextLine().trim());
                if( grade >= 1.0 && grade <= 5.0){
                    return grade;
                }
                else{
                    System.out.println(" Grade must be between 0.0 and 5.0. Try again.");
                }
            } catch(NumberFormatException e){
                System.out.println(" Invalid input. Please enter a number.");
            }
        }
    }
    static void gradesAverage(){
        if(count == 0){
            System.out.println("\n No students found. Please add a student first.");
            return;
        }
        System.out.printf("\n%-25s %-10s %-10s %-10s%n", "Names", "Midterms" , "Finals", "General Average");
        System.out.println("---------------------------------------------------------------");
        for(int i=0; i < count; i++){
            if(students[i][0] == null || students[i][1] == null || students[i][2] == null){
               continue;
            }
            double midterm = Double.parseDouble(students[i][1]);
            double finals = Double.parseDouble(students[i][2]);
            double average= (midterm + finals) / 2.0;
            
            System.out.printf("%-25s %-10s %-10s %-10.2f%n", 
            students[i][0], 
            students[i][1], 
            students[i][2], 
            average);
       }
    }
    static void sortGrades(){
        if(count == 0){
            System.out.println("\n No students found. Please add a student first.");
            return;
        }
        for(int i= 0; i < count; i++){
            for(int j =0; j < count - i - 1; j++){
                double currentStudent = (Double.parseDouble(students[j][1]) + Double.parseDouble(students[j][2])) / 2.0;
                double nextStudent = (Double.parseDouble(students[j + 1][1]) + Double.parseDouble(students[j + 1][2])) / 2.0;
                
                if(currentStudent > nextStudent){
                    String []temp=students[j];
                    students[j]=students[j + 1];
                    students[j+1]=temp;
               }  
            }
        }
    }
    static void searchStudents(){
        if(count == 0){
            System.out.println("\n No students found. Please add a student first.");
            return;
        }
        boolean isFound=false;
        System.out.print("\nEnter name: ");
        String name=scan.nextLine().trim();
        
        for (String[] student : students) {
            if (student[0].equalsIgnoreCase(name)) {
                double midterm = Double.parseDouble(student[1]);
                double finals = Double.parseDouble(student[2]);
                double average= (midterm + finals) / 2.0;
                System.out.printf("\n%-25s %-10s %-10s %-10s%n", "Names", "Midterms" , "Finals", "General Average");
                System.out.println("---------------------------------------------------------------");
                System.out.printf("%-25s %-10s %-10s %-10.2f%n", student[0], student[1], student[2], average);
                isFound=true;
                break;
            }
        }
        if(!isFound){
            System.out.println(name + " not found");
        }
    }
}
