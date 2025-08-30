package TesterInterviewCodes;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int n = 9476;
		int digits = getDigitCount(n);
		//System.out.println(digits);
		int arm=0,d=0;
		int num=n;
		for(int i=0;i<digits;i++)
		{
			d=num%10;
			num=num/10;
			System.out.println(d);
			arm=(int)(arm+Math.pow(d, digits));
		}
		System.out.println(arm);
		if(n==arm)
		{
			System.out.println("Given Number is an Armstrong Number");
		}
		else
		{
			System.out.println("Given Number is not an Armstrong Number");
		}

	}
	
	private static int getDigitCount(int num)
	{
		int count =0;
		while(num!=0)
		{
			num=num/10;
			count++;
		}
		return count;
	}
	
	protected int[][] AddMatrixs(int[][] m1,int[][] m2)
	{
		int r=m1.length,c=m1[0].length;
		int[][] Added= new int[r][c];
		for(int i=0;i<r;i++)
		{
			for(int k=0;k<c;k++)
			{
				Added[i][k]=m1[i][k]+m2[i][k];
			}
		}
		 return Added;
	}

}
