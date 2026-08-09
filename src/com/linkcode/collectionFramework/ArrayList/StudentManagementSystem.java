package com.linkcode.collectionFramework.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StudentManagementSystem {

		    static ArrayList<Student> students = new ArrayList<>();
		    static Scanner sc = new Scanner(System.in);

		    public static void main(String[] args) {

		        int choice;

		        do {
		            System.out.println("\n===== Student Management System =====");
		            System.out.println("1. Add Student");
		            System.out.println("2. View Students");
		            System.out.println("3. Search Student");
		            System.out.println("4. Update Marks");
		            System.out.println("5. Delete Student");
		            System.out.println("6. Exit");
		            System.out.print("Enter your choice: ");

		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    addStudent();
		                    break;
		                case 2:
		                    viewStudents();
		                    break;
		                case 3:
		                    searchStudent();
		                    break;
		                case 4:
		                    updateMarks();
		                    break;
		                case 5:
		                    deleteStudent();
		                    break;
		                case 6:
		                    System.out.println("Exiting program...");
		                    break;
		                default:
		                    System.out.println("Invalid choice! Try again.");
		            }

		        } while (choice != 6);
		    }

		    // Add Student
		    static void addStudent() {
		        try {
		            System.out.print("Enter ID: ");
		            int id = sc.nextInt();
		            sc.nextLine();

		            System.out.print("Enter Name: ");
		            String name = sc.nextLine();

		            System.out.print("Enter Age: ");
		            int age = sc.nextInt();
		            sc.nextLine();

		            System.out.print("Enter Course: ");
		            String course = sc.nextLine();

		            System.out.print("Enter Marks: ");
		            double marks = sc.nextDouble();

		            students.add(new Student(id, name, age, course, marks));
		            System.out.println("Student added successfully!");

		        } catch (Exception e) {
		            System.out.println("Invalid input! Please try again.");
		            sc.nextLine();
		        }
		    }

		    // View Students
		    static void viewStudents() {
		        if (students.isEmpty()) {
		            System.out.println("No student records found!");
		            return;
		        }

		        for (Student s : students) {
		            s.display();
		        }
		    }

		    // Search Student
		    static void searchStudent() {
		        System.out.print("Enter ID to search: ");
		        int id = sc.nextInt();

		        for (Student s : students) {
		            if (s.getId() == id) {
		                s.display();
		                return;
		            }
		        }
		        System.out.println("Student not found!");
		    }

		    // Update Marks
		    static void updateMarks() {
		        System.out.print("Enter ID to update: ");
		        int id = sc.nextInt();

		        for (Student s : students) {
		            if (s.getId() == id) {
		                System.out.print("Enter new marks: ");
		                double marks = sc.nextDouble();
		                s.setMarks(marks);
		                System.out.println("Marks updated successfully!");
		                return;
		            }
		        }
		        System.out.println("Student not found!");
		    }

		    // Delete Student
		    static void deleteStudent() {
		        System.out.print("Enter ID to delete: ");
		        int id = sc.nextInt();

		        Iterator<Student> iterator = students.iterator();

		        while (iterator.hasNext()) {
		            Student s = iterator.next();
		            if (s.getId() == id) {
		                iterator.remove();
		                System.out.println("Student deleted successfully!");
		                return;
		            }
		        }
		        System.out.println("Student not found!");
		    }
		}


