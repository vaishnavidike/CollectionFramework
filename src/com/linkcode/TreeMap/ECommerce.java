package com.linkcode.TreeMap;

import java.util.Scanner;
import java.util.SortedMap;
import java.util.TreeMap;

public class ECommerce {
	
	static Scanner sc=new Scanner(System.in);
	static TreeMap<Integer, String>products=new TreeMap<Integer, String>();
	public static void main(String[] args) {
		
		intializeProducts();
		boolean flag=true;
		
		while(flag) {
			System.out.println("-----------Shopping App-------------");
			System.out.println("1.Add Product");
			System.out.println("2.Display all product");
			System.out.println("3.Filter by Range");
			System.out.println("4.Sort product High to Low");
			System.out.println("5.Sort product Low to High");
			System.out.println("6.Exit");
			
			int ch=sc.nextInt();
			switch(ch) {
			case 1->addProduct();
			case 2-> {
				System.out.println("-------Product List--------");
				displayProducts();
			}
			case 3-> filterProducts();
			case 4-> sortHighToLow();
			case 5->{
				System.out.println("------Product List(Low to High)--------");
				displayProducts();
			}
			case 6->flag=false;
			default -> System.out.println("Invalid choice!");
			}
		}
		
	}
	private static void addProduct() {
		System.out.println("-----------Add Product----------");
		System.out.println("Enter Product name");
		String name=sc.next();
		
		System.out.println("Enter Product Price");
        int price=sc.nextInt();
        products.put(price, name);
        System.out.println("Product added Successfully..");
        
	}
	private static void sortHighToLow() {
		System.out.println("---------Product List---------");
		products.descendingMap().forEach((key, val)->System.out.println(val+" : "+key));	
	
	}
	
	private static void displayProducts() {
//		System.out.println("-------Product List--------");
		products.forEach((key,val)->System.out.println(val+" : "+key));
		System.out.println("----------------------------");
	}
	
	private static void filterProducts() {
		System.out.println("Enter max range:");
		int max=sc.nextInt();
		System.out.println("Enter min range:");
		int min=sc.nextInt();
		
		SortedMap<Integer,String>filteredproducts=products.subMap(min, max);
		System.out.println("-------------------Filtered Product-------------------");
		filteredproducts.forEach((key,val)->System.out.println(val+" : "+key));
		System.out.println("-------------------------------------------------------");	
		
	}
	
	private static void intializeProducts() {
		products.put(5000, "Watch");
		products.put(500, "Shirt");
		products.put(49000, "Mobile");
		products.put(80000, "Laptop");
		products.put(1200, "Shoes");
		
	}

}
