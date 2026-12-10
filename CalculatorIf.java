package mypackage;

import java.util.Scanner;

public class CalculatorIf {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
        
		System.out.println("enter first number:");
		double num1 = sc.nextDouble();
		
		System.out.println("enter second number:");
		double num2 = sc.nextDouble();
		
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		
		System.out.print("enter your choice:");
		int choice = sc.nextInt();
		
		if (choice == 1) {
			System.out.println("Result=" + (num1 + num2));
		}
		else if (choice == 2) {
			System.out.println("Result=" + (num1 - num2));
		}
		else if (choice == 3) {
			System.out.println("Result=" + (num1 * num2));
		}
		else if (choice ==4) {
			if (num2!=0) {
				System.out.println("Result=" + (num1 / num2));
			}else {
				System.out.println("division by zero is not possible");
			}
		}
		else {
			System.out.println("invalid choice");
		}
		
		sc.close();
	}
}



