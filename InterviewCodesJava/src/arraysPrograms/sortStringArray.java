package arraysPrograms;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class sortStringArray {

	public static void main(String[] args) {
		List<String> arr = new ArrayList<>(List.of("Aznt","Animal","Zebra","Kangaro","Bird","Cat"));
		 Collections.sort(arr);
		 System.out.println(arr);
		

	}

}
