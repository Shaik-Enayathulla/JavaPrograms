package GeneralCodes;

import java.util.Scanner;

public class PrintStars {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the number of rows"); 
		int rows = sc.nextInt(); 
		printStars(rows); 
		} 
		public static void printStars(int n){ 
		for(int i=n;i>=0;i--){ 
		for(int j=0;j<=i;j++){ 
		System.out.print("* "); 
		} 
		System.out.println();

	}
		}
}
