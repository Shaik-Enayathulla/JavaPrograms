package TesterInterviewCodes;

public class ReverseTheWordsOfSentence {

	public static void main(String[] args) {
		String stn = "This the Java program for Practice";
		String[] stn_arr = stn.split("\s");
		String res="";
		for(String s : stn_arr)
		{
			res+="    "+reverseWord(s);
		}
		//res=res.strip();
		System.out.println(res.strip());

	}
	
	private static String reverseWord(String str)
	{
		/*StringBuffer sb = new StringBuffer(str);
		return sb.reverse().toString();*/
		char[] chs = str.toCharArray();
		String r="";
		for(int i=chs.length-1;i>=0;i--)
		{
			r+=chs[i];
		}
		return r;
		
	}

}
