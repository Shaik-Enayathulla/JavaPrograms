package GeneralCodes;

import java.util.Arrays;
import java.util.List;

class TestResult{
	String testName;
	String result;
	int time;
	
	public TestResult(String testName,String result, int time)
	{
		this.testName=testName;
		this.result=result;
		this.time=time;
	}
	

public class EmapInterviewProgram {

	 public static void main(String[] args) {
	        
	        List<TestResult> results = Arrays.asList(
	            new TestResult("LoginTest", "pass", 1200),
	            new TestResult("SignupTest", "fail", 1500),
	            new TestResult("SearchTest", "pass", 800),
	            new TestResult("CheckoutTest", "pass", 2000)
	        );
	        int pass=0,fail=0;
	        
	        for(TestResult obj:results)
	        {
	           if(obj.result.equalsIgnoreCase("Pass"))
	           {
	        	   pass++;
	           }
	           else
	           {
	        	   fail++;
	           }
	        }
	        System.out.println(pass);
	        System.out.println(fail);
	    }
	}


}
