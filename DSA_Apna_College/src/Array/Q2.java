package Array;

import java.util.Iterator;
import java.util.Scanner;

public class Q2 {
	
	
	public static void main(String[] args) {
		
//	Take an array of names as input from the user and print them on the screen.
		
		
		 Scanner sc = new Scanner(System.in);
	      
		 
		 System.out.println("Enter size = ");
		 int size=sc.nextInt();
		 
		 String names[]=new String[size];
		 
		 
		 for (int i = 0; i < size; i++) {
			 
			System.out.println("Enter name = ");
			 names[i]=sc.next();	
		}
		 
		 
		 for (int i = 0; i < names.length; i++) {
			 
			System.out.println("name " +(i+1)+ " is = "+names[i]);
		}

		
		
	}

}
