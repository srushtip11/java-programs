package mypackage;

public class ArrayDemo {

	public static void main(String[] args) {
		int data [][] = {{1,2,3},
		                 {4,5,6},
		                 {7,8,9}
		                };
		
		//print an array
		//loop for row
		for (int row =0; row<3; row ++) {
			
			//loop for column
			for (int col =0; col<3; col ++)
				System.out.println (data [row] [col]+"");
				
			//This is first for loop
				System.out.println();
		}
	}
}

