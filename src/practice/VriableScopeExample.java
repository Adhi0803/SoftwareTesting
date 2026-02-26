package practice;

public class VariableScopeExample {
   //class level variables/attributes - global scope - across the entire class
	
	String name;
	int age;
	 
	void empDetails() {
		name = "Sarita";
		age = 30;
		System.out.println("Employee name:" + name);
		System.out.println("Employee age:" + age);
		
	}
	
	void QATeamDetails() {
		System.out.println("QA Team member:" + name);
	}
	
	public static void main(String[] args) {
		
		VariableScopeExample obj = new VariableScopeExample();
		obj.name = "Sachin";   //This value will be overwritten
		obj.empDetails();
		obj.QATeamDetails();
		
		

	}

}
