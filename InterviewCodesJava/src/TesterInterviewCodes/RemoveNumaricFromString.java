package TesterInterviewCodes;

public class RemoveNumaricFromString {

	public static void main(String[] args) {
		String s = "S190TybR^593bYr RY759fb857";
		String newStr = "";
		char[] cs = s.toCharArray();
		
		for(char i : cs)
		{
			if(isNumaric(i)>=0)
			{
				continue;
			}
			else
			{
				newStr=newStr+i;
			}
		}
		System.out.println("After removing the numrich chars the string is: "+newStr);

	}

	private static int isNumaric(char c) {
		// TODO Auto-generated method stub
		return "1234567890".indexOf(c);
	}

}
