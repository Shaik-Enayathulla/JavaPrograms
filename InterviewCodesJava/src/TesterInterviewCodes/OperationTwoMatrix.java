package TesterInterviewCodes;

import java.util.Scanner;

import SupportingPackage.StringAnagrams;

public class OperationTwoMatrix extends StringAnagrams {

	public static void main(String[] args) {
		int m1[][],m2[][];
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row for matrix");
		int r=sc.nextInt();
		System.out.println("Enter the no.of columns for matrix");
		int c=sc.nextInt();
		
		System.out.println("Enter the Elements for First Matrix:");
		m1=inputValue(sc,r,c);  //Passing elements to first Matrix
		System.out.println("Enter the Elements for Second Matrix:");
		m2=inputValue(sc,r,c);  //passing elements into second matrix
		System.out.println("\nPrint of First Matrix:");
		printMatrix(m1);  //printing the first matrix
		System.out.println("\nPrint of Second Matrix:");
		printMatrix(m2); //print of second matrix
		
		System.out.println("\nAdded Matrix");
		ArmstrongNumber a = new ArmstrongNumber();
		printMatrix(a.AddMatrixs(m1, m2));  //Adding to matrix and print the same in console
		
		System.out.println("\nPrint of Multiplication of Two matrixes");
		printMatrix(MultipleMatrixs(m1,m2));

	}
	
	static void printMatrix(int[][] mtx)
	{
		int r=mtx.length,c=mtx[0].length;
		
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				System.out.print(mtx[i][j]+" ");
			}
			System.out.println();
		}
		
	}
	
	private static int[][] inputValue(Scanner s,int row, int col)
	{
		int mtx[][] = new int[row][col];
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.printf("Enter the  element at %d,%d \n",i,j);
				mtx[i][j]=s.nextInt();
			}
		}
		return mtx;
	}

}
