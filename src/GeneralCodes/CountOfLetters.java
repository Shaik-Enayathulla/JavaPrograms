package GeneralCodes;

public class CountOfLetters {

	public static void main(String[] args) {
		String s = "shaikshaikshaikShaikshaikShaik";
		char[] input=s.toCharArray();
		String output="";
		for(int i=0;i<input.length;i++) {
			int count=1;
			for(int j=i+1;j<input.length;j++)
			{
				if(input[i]==input[j])
				{
					count++;
					input[j]='*';
				}
			}
			if(input[i]!='*')
			{
				output=output+s.charAt(i)+count;
			}
		}
		System.out.println(output);

	}

}
