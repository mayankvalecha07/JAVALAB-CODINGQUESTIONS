package JavaLabPlan;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks);
    }
}

public class p1 {
    static ArrayList<Student> students = new ArrayList<>();
    static HashSet<Integer> rollNumbers = new HashSet<>();
    static HashSet<String> studentNames = new HashSet<>();
    static HashMap<Integer, Student> studentRecords = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        if (rollNumbers.contains(rollNo)) {
            System.out.println("This roll number is already registered.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        if (studentNames.contains(name)) {
            System.out.println("A student with this name already exists.");
            return;
        }

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        Student student = new Student(rollNo, name, marks);
        students.add(student);
        rollNumbers.add(rollNo);
        studentNames.add(name);
        studentRecords.put(rollNo, student);

        System.out.println("Student added successfully.");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.println("\nStudent Records");
        for (Student student : students) {
            student.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter roll number to search: ");
        int rollNo = sc.nextInt();

        Student student = studentRecords.get(rollNo);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            student.display();
        }
    }

    static void updateStudent() {
        System.out.print("Enter roll number to update: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        Student student = studentRecords.get(rollNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String newName = sc.nextLine();

        if (!newName.equals(student.name) && studentNames.contains(newName)) {
            System.out.println("That name is already being used.");
            return;
        }

        System.out.print("Enter new marks: ");
        double newMarks = sc.nextDouble();

        studentNames.remove(student.name);
        studentNames.add(newName);
        student.name = newName;
        student.marks = newMarks;

        System.out.println("Student details updated.");
    }

    static void deleteStudent() {
        System.out.print("Enter roll number to delete: ");
        int rollNo = sc.nextInt();

        Student student = studentRecords.remove(rollNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        rollNumbers.remove(rollNo);
        studentNames.remove(student.name);

        System.out.println("Student record deleted.");
    }

    static void sortByMarks() {
        students.sort(Comparator.comparingDouble((Student s) -> s.marks).reversed());
        System.out.println("\nStudents sorted by marks (highest first):");
        displayStudents();
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Student Record Manager =====");
            System.out.println("1. Add student");
            System.out.println("2. Display students");
            System.out.println("3. Search student");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("6. Sort by marks");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    sortByMarks();
                    break;
                case 7:
                    System.out.println("Closing the student record manager.");
                    break;
                default:
                    System.out.println("Please enter a valid option.");
            }
        } while (choice != 7);

        sc.close();
    }
}
