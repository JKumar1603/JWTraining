package com;

import java.util.Scanner;

public class ThirdProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Id: ");
		int id = sc.nextInt();
		
		System.out.println("Enter Name: ");
		String name = sc.next();
		
		System.out.println("Enter Age: ");
		int age = sc.nextInt();
		
		System.out.println("Enter Salary: ");
		double salary = sc.nextDouble();
		
		System.out.println("Enter Designation: ");
		String designation = sc.next();
		
		System.out.println("Employee Details: ");
		
		System.out.println("My Id is: "+id);
		System.out.println("My Name is: "+name);
		System.out.println("My Age is: "+age);
		System.out.println("My Salary is: "+salary);
		System.out.println("My Designation is: "+designation);
	}
}
