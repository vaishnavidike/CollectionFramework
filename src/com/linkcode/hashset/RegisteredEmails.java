package com.linkcode.hashset;

import java.util.HashSet;
import java.util.Scanner;

public class RegisteredEmails {
	
	static HashSet<String> emails=emails=new HashSet<String>();
	static Scanner sc=new Scanner(System.in);
	
	public static void main(String[] args) {
		boolean flag=true;
		while(flag) {
			System.out.println("----------Login System----------");
			System.out.println("1.Create new Account");
			System.out.println("2.Login");
			System.out.println("3.Exit");
			System.out.println("---------------------------------");
			System.out.println("Enter your choice: ");
			
			int ch=sc.nextInt();
			System.out.println("Enter Email");
			
			String email=sc.next();
			switch(ch) {
			case 1-> Registration(email);
			case 2-> Login(email);
			case 3-> flag=false;
			
			}
			
		}
	}

	private static void Login(String email) {
		if(emails.contains(email)) {
			System.out.println("User verified");
		}else {
			System.out.println("User not verified");
		}
	}

	private static void Registration(String email) {
		boolean isadded=emails.add(email);
		if(isadded) {
			System.out.println("Account created");
		}else {
			System.out.println("User Already Present..........Please Login");
		}
		
	}

}
