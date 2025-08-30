package TesterInterviewCodes;

public class ContinueNadBreak {

	public static void main(String[] args) {
		int[] n = {10,20,30,40,50,60,70,80};
		for(int k:n)
		{
			if(k==20 || k==50)
			{
				continue;
			}
			if(k==70)
			{
				break;
			}
			System.out.println(k);
		}

	}

}
