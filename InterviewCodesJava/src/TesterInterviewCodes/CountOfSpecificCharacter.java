package TesterInterviewCodes;

import java.util.HashMap;
import java.util.Map;

public class CountOfSpecificCharacter {

	public static void main(String[] args) {
		String s = "Java Program Practice for Study";
		Map<Character,Integer> mp = new HashMap<Character,Integer>();
		for(int i=0;i<s.length();i++)
		{
				int flag=0;
				char ch = s.charAt(i);
				if(ch==' ' || mp.containsKey(ch))
				{
					continue;
				}
				
				for(int j=0;j<s.length();j++)
				{
					if(s.charAt(j)==ch)
					{
						flag++;
					}
					
				}
				mp.put(ch, flag);
		}
				
			System.out.println(mp);
		
		}

	}
