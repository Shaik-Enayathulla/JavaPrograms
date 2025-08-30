package TesterInterviewCodes;

public class ReverseOfNumber {

	public static void main(String[] args) {
		int n=12345;
	    String str = String.valueOf(n);
	    StringBuilder sb = new StringBuilder(str);
	    str = sb.reverse().toString();
	    n=Integer.parseInt(str);
	    System.out.println(n);

	}

}
