package mypackage;

import java.util.Scanner;

public class CountPrime {

	public static void main(String[] args) {
		int n;
		int nums[] = null;
		Scanner s = new Scanner (System.in);
		
		//Accept value of n
		System.out.println("how many numbers :");
		n = s.nextInt();
		
		//Create array
		nums = new int[n];
		System.out.println("enter" +n+ "integers");
		for (int i=0; i<n; i++) {
			nums [i] = s.nextInt();
		}
		  int count = 0;
		  for (int i=0; i<n; i++) {
			  
		//Check whether nums [i] is prime or not
			  
			  int d = 2;
			  
			  for (;d < nums[i];d++) {
				  if (nums[i] % d == 0);
				    break;
   			  }
			 System.out.println("d=" +d+ "nums[i] =" +nums[i]);
			   if (d >= nums [i])
				  count ++;
		  }
		    System.out.println("prime count:" + count);
      }
   }

