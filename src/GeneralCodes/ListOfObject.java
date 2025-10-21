package GeneralCodes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Animal{
	String name;
	String type;
	int age;
	double height;
	
	Animal(String name,String type, int age,double d )
	{
		this.name=name;
		this.type=type;
		this.age=age;
		this.height=d;
	}
}

public class ListOfObject {
	
	

	public static void main(String[] args) {
		
		//Animal an= new Animal();
		
		List<Animal> animals = Arrays.asList(
				new Animal("Cat","Doastic",10,3.4),
				new Animal("Tiger","Wild",23,6.8),
				new Animal("Lepord","Wild",13,5.4),
				new Animal("Elephant","Doastic",40,12.5),
				new Animal("Lion","Wild",40,12.5),
				new Animal("Deer","Doastic",33,10.5),
				new Animal("Snake","Wild",53,14.5));
		

		for(Animal ty:animals)
		{
			while(ty.type.equalsIgnoreCase("Wild"))
			{
				System.out.println(ty.name);
				break;
			}
		}
		
		
		
	}

}
