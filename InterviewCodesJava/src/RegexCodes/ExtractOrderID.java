package RegexCodes;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractOrderID {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String user_info = sc.nextLine(); //You have order the product successfully track the it with #DAR-1035758 at DTDC courier page.
		
		Pattern pattern = Pattern.compile("#DAR-\\d{6,10}");
		Matcher m1= pattern.matcher(user_info);
		Pattern p2 = Pattern.compile("#([a-zA-Z]{3})-(\\d{6,10})");
		Matcher m2 = p2.matcher(user_info);
		if(m1.find())
		{
			System.out.println("Find the matcher in input String");
			String order_id = m1.group();
			System.out.println("The order id is: "+order_id);
		}
		else
		{
			System.out.println("Did find the matcher for m1");
		}
		if(m2.find())
		{
			
			System.out.println("Find the matcher in input String for m2");
			String order_num = m2.group(2);
			System.out.println("The Order Id Number is: "+order_num);
			System.out.println("Extracted the order Id");
		}

	}

}
