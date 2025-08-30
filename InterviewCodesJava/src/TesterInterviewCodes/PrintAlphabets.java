package TesterInterviewCodes;

public class PrintAlphabets {

	public static void main(String[] args) {
		System.out.printf("The Alphabets from \"A\" to \"Z\"\n");
		for(char i='A';i<='z';i++)
		{
			if((int)i>=91 && (int)i<=96)
			{
				continue;
			}
			System.out.printf("%c",i);
		}

	}

}
