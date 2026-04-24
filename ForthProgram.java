package com;

import java.util.Scanner;

public class ForthProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter value of A:");
		int a = sc.nextInt();
		System.out.println("Enter value of B:");
		int b = sc.nextInt();
		
		int sum = a+b;
		System.out.println("Sum = "+sum);
		
		if(a>b) {
			System.out.println("A is greater than B");
		} else{
			System.out.println("B is Greater");
		}
		
		
	}
}
