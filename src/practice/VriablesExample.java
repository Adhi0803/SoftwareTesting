package practice;

public class VriablesExample {

	public static void main(String[] args) {
		
		/*Objective: To understand Variables in Java
		 * 
		 */
		// Variable Declaration
		int age;
		String name;
		double price;
		
		//Variable Initialization
		
		age = 25;
		name = "John Doe";
		price = 19.99;

		System.out.println(age);
		System.out.println(name);
		name = "Jane smith" ; //Re-initialization
				
	    System.out.println(name);
		System.out.println(price);
		
		System.out.println("My name is" + name + "My age is" +age);
		
		//Variable Declaration and Initialization in a single line
		int quantity = 50;
		
		System.out.println();
		
		//declare and initialize multiple variables
		int a = 10, b = 20, c =30;


	}

}
