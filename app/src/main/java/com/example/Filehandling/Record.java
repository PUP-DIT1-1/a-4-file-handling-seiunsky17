
package com.example.Filehandling;
import java.util.*;
import java.io.*;
public class Record {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nStudent Record Menu");
            System.out.println("1. Add Student Record");
            System.out.println("2. View Student Records");
            System.out.println("3. Update Student Record");
            System.out.println("4. Delete Student Record");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addRecord(scanner);
                    break;
                case "2":
                    viewRecords();
                    break;
                case "3":
                    updateRecord(scanner);
                    break;
                case "4":
                    deleteRecord(scanner);
                    break;
                case "5":
                    System.out.println("Exiting the program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addRecord(Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter student age: ");
        String age = sc.nextLine();
        System.out.print("Enter student grade: ");
        String grade = sc.nextLine();

        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(FILE_NAME, true)))) {
            out.println(name + ", " + age + ", " + grade);
            System.out.println("Student record added successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    private static void viewRecords() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No student records found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("\nStudent Records:");
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                found = true;
            }
            if (!found) System.out.println("No student records found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    private static void updateRecord(Scanner sc) {
        System.out.print("Enter the name of the student to update: ");
        String targetName = sc.nextLine();
        List<String> records = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(targetName + ",")) {
                    System.out.print("Enter new age: ");
                    String age = sc.nextLine();
                    System.out.print("Enter new grade: ");
                    String grade = sc.nextLine();
                    records.add(targetName + ", " + age + ", " + grade);
                    found = true;
                } else {
                    records.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("No student records found.");
            return;
        }

        if (found) {
            saveAll(records);
            System.out.println("Student record updated successfully.");
        } else {
            System.out.println("Student record not found.");
        }
    }

    private static void deleteRecord(Scanner sc) {
        System.out.print("Enter the name of the student to delete: ");
        String targetName = sc.nextLine();
        List<String> records = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith(targetName + ",")) {
                    records.add(line);
                } else {
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("No student records found.");
            return;
        }

        if (found) {
            saveAll(records);
            System.out.println("Student record deleted successfully.");
        } else {
            System.out.println("Student record not found.");
        }
    }

    private static void saveAll(List<String> records) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (String r : records) out.println(r);
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}
