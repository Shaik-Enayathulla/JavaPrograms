package GeneralCodes;

public class CommandLineArguments {

	public static void main(String[] args) {
		if(args.length>0)
		{
			System.out.println("Command Line Arguments"+" are added");
			for(String val:args)
			{
				System.out.println(val);
			}
		}
		else
		{
			System.out.println("Their is no command line arrguments	");
		}
	}

}
