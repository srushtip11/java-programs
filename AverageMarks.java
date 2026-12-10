package mypackage;

import java.util.Scanner;

public class AverageMarks {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.print("enter number of students:");
		    int n = sc.nextInt();
		    int sum = 0;
		    
		   for (int i=1; i<=n; i++) {
			   System.out.print("enter marks of students"+i+":");
			     int marks = sc.nextInt();
			     sum = sum + marks;
		   }
		   
		   double average = (double) sum / n;
		   
		 System.out.println("average marks=" + average);
	}
}


