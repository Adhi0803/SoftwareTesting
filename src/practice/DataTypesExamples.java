package practice;

public class DataTypesExamples {

	public static void main(String[] args) {
        
		int age = 30;
		
		//Primitive Data Types
		//Numerical Data Types - Primitives
		byte smallNumber = 100;  //Range: -128 to 127
		short mediumNumber = 1000;
		int largeNumber = 1000000;
		long biggerNumber = 100000000;
		
		float price = 19.99f;
		double precisePrice = 19.9999999;
		
		//Non Numerical Data Types - Primitives
		char grade ='A';
		boolean execPass = false;
		
		//Non-Primitives Data Types
		String name = "John Doe";
		
		//Wide Casting - Automatic Type Conversion
		
		int num1 = 100; //declared as int
		System.out.println(num1); //Output: 100
		
		double num2 = num1;  //int is automatically converted to double
		System.out.println(num2);
		
		System.out.println(smallNumber);  // Output: 127
		float num3 = smallNumber; //byte is automatically converted to float
		System.out.println(num3); //Output: 127.0
		
		//Narrow Casting - Manual Type Conversion
		System.out.println("Narrow Casting Example:");
		System.out.println(precisePrice);
		byte num4 = (byte) precisePrice;
		System.out.println(num4);
		
		var num5 = true; //Using var for 
		
		//Arrays and Classes are also non-primitive data types but we will cover them in later 


		
		
		
	}

}
