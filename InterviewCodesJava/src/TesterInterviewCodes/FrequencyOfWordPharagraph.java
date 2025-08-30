package TesterInterviewCodes;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfWordPharagraph {

	public static void main(String[] args) {
		String str = "Need to go to Exam then need to clear the exam need to pass the exam";
		String strarr[] = str.split("\s");
		Map<String,Integer> res = new HashMap<String,Integer>();
		res.putAll(countWord(strarr));
		System.out.println(res);

	}
	
	private static HashMap<String,Integer> countWord(String[] fre)
	{
		Map<String,Integer> r = new HashMap<String,Integer>();
		
		for(int i=0;i<fre.length;i++)
		{
			int counter =1;
			for(int j=i+1;j<fre.length;j++)
			{
				if(fre[i].equalsIgnoreCase(fre[j]))
				{
					counter++;
					fre[j]="";
				}
			}
			if(fre[i]!="")
			{
				r.put(fre[i], counter);
			}
			
		}
		return (HashMap<String, Integer>) r;
		
	}

}
