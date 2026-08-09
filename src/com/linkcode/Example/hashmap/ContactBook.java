package com.linkcode.Example.hashmap;

import java.util.HashMap;
import java.util.Scanner;

public class ContactBook {

    static HashMap<String, Long> contacts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        contacts.put("Shrutika", 9876543210L);
        contacts.put("Neha", 9123456780L);

        boolean flag = true;

        while (flag) {
            System.out.println("\n------ Contact Book ------");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Display All Contacts");
            System.out.println("4. Exit");
            System.out.println("Enter your choice:");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> addContact();
                case 2 -> searchContact();
                case 3 -> displayContacts();
                case 4 -> {
                    System.out.println("Exiting...");
                    flag = false;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addContact() {
        System.out.println("Enter name:");
        String name = sc.next();

        if (contacts.containsKey(name)) {
            System.out.println("Contact already present!");
            return;
        }

        System.out.println("Enter number:");
        long number = sc.nextLong();

        contacts.put(name, number);
        System.out.println("Contact saved!");
    }

    private static void searchContact() {
        System.out.println("Enter name to search:");
        String name = sc.next();

        if (contacts.containsKey(name)) {
            System.out.println("Number: " + contacts.get(name));
        } else {
            System.out.println("Contact not found!");
        }
    }

    private static void displayContacts() {
        System.out.println("\n--- All Contacts ---");

        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (String name : contacts.keySet()) {
            System.out.println(name + " : " + contacts.get(name));
        }
    }
}