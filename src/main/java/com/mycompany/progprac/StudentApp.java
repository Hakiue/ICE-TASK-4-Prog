package com.mycompany.progprac;

import java.util.Arrays;
import java.util.Scanner;

public class StudentApp {
    private static void menu() {
        System.out.println("\n========== STUDENT MARKS MENU ==========");
        System.out.println("1. Add student");
        System.out.println("2. Search student by ID");
        System.out.println("3. Update marks");
        System.out.println("4. View report");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager mgr = new StudentManager();

        boolean run = true;
        while (run) {
            menu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Enter full name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter marks separated by spaces (e.g., 55 66 77): ");
                    String[] parts = sc.nextLine().trim().split("\\s+");
                    int[] marks = new int[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        try { marks[i] = Integer.parseInt(parts[i]); }
                        catch (NumberFormatException e) { marks[i] = 0; }
                    }
                    boolean ok = mgr.addStudent(new Student(id, name, marks));
                    System.out.println(ok ? "Student added." : "Duplicate ID or invalid.");
                    break;
                }
                case "2": {
                    System.out.print("Enter ID to search: ");
                    Student s = mgr.findById(sc.nextLine().trim());
                    if (s == null) System.out.println("Not found.");
                    else {
                        System.out.println("Found: " + s.getFullName());
                        System.out.println("Marks: " + Arrays.toString(s.getMarks()));
                        System.out.printf("Average: %.2f, Highest: %d\n", s.getAverage(), s.getHighest());
                    }
                    break;
                }
                case "3": {
                    System.out.print("Enter ID to update: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Enter NEW marks separated by spaces: ");
                    String[] parts = sc.nextLine().trim().split("\\s+");
                    int[] marks = new int[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        try { marks[i] = Integer.parseInt(parts[i]); }
                        catch (NumberFormatException e) { marks[i] = 0; }
                    }
                    boolean ok = mgr.updateMarks(id, marks);
                    System.out.println(ok ? "Marks updated." : "Student not found.");
                    break;
                }
                case "4": {
                    System.out.println(mgr.buildReport());
                    break;
                }
                case "5": {
                    System.out.println("Goodbye!");
                    run = false;
                    break;
                }
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
