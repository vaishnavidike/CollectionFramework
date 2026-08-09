package com.linkcode.Collectionframework1;

import java.util.ArrayList;
import java.util.Scanner;

public class Shopping {
	
	static Scanner sc=new Scanner(System.in);
	
	 static ArrayList<Product> products = new ArrayList<Product>();
	
	public static void main(String[] args) {
		boolean flag=true;
		while(flag) {
		System.out.println("---------Shopping Card-----------");
		System.out.println("1.add card");
		System.out.println("2.Remove from card");
		System.out.println("3.Display Card");
		System.out.println("4.Exit");
		System.out.println("Enter your choice");
		
		int ch=sc.nextInt();
		switch(ch) {
		case 1->addcard();
		case 2->removeFromCart();
		case 3->displayCard();
		case 4->flag=false;
		}
		}
		
	}

	private static void removeFromCart() {
	        System.out.print("Enter product id to remove: ");
	        int id = sc.nextInt();

	        boolean found = false;

	        for (Product pr : products) {
	            if (pr.getId() == id) {
	                products.remove(pr);
	                System.out.println("Product removed successfully!");
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("Product not found!");
	        }
	    }

	  
	

	private static void displayCard() {
		System.out.println("------------------------------ ----------------List -----------------------------------------------------------");
		System.out.println("---------------------------------------------------------------------------------------------------------------");
		System.out.println("|   Product Id  |     Product name   |    Product Price    |     Product Qunatity     |     Amount to Pay     |");
		System.out.println("----------------------------------------------------------------------------------------------------------------");
		for(Product pr:products) {
			System.out.println("\t"+pr.getId()+"\t|\t"+pr.getPname()+"\t\t|\t\t"+pr.getPrice()+"\t|\t"+pr.getQn()+"\t\t|\t"+(pr.getQn()*pr.getPrice()));
		}
		System.out.println("--------------------------------------------------------------------");
		
		
	}

	private static void addcard() {
		System.out.println("Enter pid");
		int id=sc.nextInt();
		System.out.println("Enetr product name");
		String pname=sc.next();
		System.out.println("Enter product price");
		double price=sc.nextDouble();
		System.out.println("enter quantity");
		int qn=sc.nextInt();
		products.add(new Product(id, pname, price, qn));
		System.out.println("");
		
	}

}
