package java_oops;

public class AccessModeExample {
	//variable name
	   protected String name = "Sarita";
	   
	   protected void printName() {
		   System.out.println(name);
	   }

	public static void main(String[] args) {
           AccessModeExample obj = new AccessModeExample();
           obj.name = "Adhira";
           obj.printName();
           
        		   
	}

}
