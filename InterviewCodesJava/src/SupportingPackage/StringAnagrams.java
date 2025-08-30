package SupportingPackage;

import java.util.Arrays;

public class StringAnagrams {
	
	public boolean anagram(String s1, String s2)
	{
		if(s1.length()!=s2.length())
		{
			return false;
		}
		
		char[] arr1 = s1.toCharArray();
		char[] arr2 = s2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		return Arrays.equals(arr1, arr2);
	}
	
	protected static int[][] MultipleMatrixs(int[][] m1,int[][] m2)
	{
		int r=m1.length,c=m1[0].length;
		int[][] Multi= new int[r][c];
		for(int i=0;i<r;i++)
		{
			for(int k=0;k<c;k++)
			{
				Multi[i][k]=m1[i][k]*m2[i][k];
			}
		}
		 return Multi;
	}
	
}

