package practice;

public class MethodsExample {
	
//	void login() {
//		System.out.println("Enter username: admin");
//		System.out.println("Enter password: admin@123");
//		System.out.println("click on login button");
//		System.out.println("Login Successful");

	

	void search(String product, String dell) {
		System.out.println("Enter product name:" + product);
		System.out.println("Enter Device name: " + dell);
		System.out.println("Click on search button");
		
			
	}

	
	void addToCart() {
	   System.out.println("Select product: dell");
	   System.out.println("Click on add to cart button");
	   System.out.println("Product added to cart");
	
}
	
//	void logout() {
//		System.out.println("Click on logout button");
//		System.out.println("Logout successful");
//		
//	}		System.out.println("Search result displayed" );

	
	public static void main(String[] args) {
		MethodsExample obj = new MethodsExample();
		
//		obj.login();
		
		
		obj.search("laptop", "dell");

	}
	
//		obj.addToCart();
//		obj.logout();
	

	
//	public static void main (String[] args) {
		//Syntax to create object of class
//		
	}