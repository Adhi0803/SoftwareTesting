package practice;

public class ConstructorExample {
	String name;
	int age;
	
	//Constructor - special method used to initialize the state of an object //constructor name
	ConstructorExample(String name, int age){
		this.name = name;
		this.age  = age;
		System.out.println(name + " " + age);
		
	}

	public static void main(String[] args) {
		ConstructorExample obj = new ConstructorExample("Sarita", 30);
	

	}

}
