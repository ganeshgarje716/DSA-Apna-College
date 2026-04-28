package Array;

import java.util.Scanner;

public class Q1 {
	
	
	
	public static void main(String[] args) {
		
		
//	Take an array as input from the user. Search for a 	
//	given number x and print the index at which it occurs.	
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size = ");
		int size=sc.nextInt();
		
		int number[] = new int[size];
		
		
      // input
		
		for (int i = 0; i < size; i++) {
			
			System.out.println("Enter Array = ");
			number[i] = sc.nextInt();
		}
		
		
		System.out.println("Enter x = ");
		int x = sc.nextInt();
		
	   // output
		
		for (int i = 0; i < number.length; i++) {
			
			if (number[i] == x) {
				
				System.out.println("x found at index = "+i);
			}
		}
		
		
		
		
		
		
	}

}
