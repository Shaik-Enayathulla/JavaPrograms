package GeneralCodes;

public class ReverseString_PreservingOfSpace {

	public static void main(String[] args) {
		String s = "Shaik Enayathulla Khan Enna";
		char[] str = s.toCharArray();
		char[] out = new char[str.length];
		
		for(int i=0;i<str.length;i++)
		{
			if(str[i]==' ')
			{
				out[i]=' ';
			}
		}
		
		int j = str.length-1;
		for(int i=0;i<str.length;i++)
		{
			
			if(str[i]!=' ')
			{
				while(out[j]==' ')
				{
					j--;
				}
				out[j]=str[i];
				j--;
			}
		
		}
		for(int i=0;i<out.length;i++)
		{
			System.out.print(out[i]);
		}
		
	}
}
