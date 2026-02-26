package practice;

public class ExceptionHandle {

	public static void main(String[] args) {
       
		//Compile time error - Syntax
		int a = 10;
		double balance = -1;
		try {
			if (balance<0) {
				throw new RuntimeException("Invalid balance");
				
			}
		}catch(Exception e) {
			System.out.println(e.getMessage());
			balance = 1000;
		}
		System.out.println("Valid balance updated:" + balance);
		
		
		
		System.out.println(a);
		
		try {
		
		//Runtime error
		int [] participantID = {1,2,3,4};
		
		for(int i=0; i<=participantID.length;i++) {
			System.out.println(participantID[i]);
			
		}
		System.out.println(a/0);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
			
		}finally {
			System.out.println("This code will always get executed");
		}
		
//		}
		
//	}catch(Exception e) {
//		System.out.println(e.getMessage());
		
//	}
	//Logical error - Infinite loop
	for(int i=0;i<=5;i++) {
		System.out.println(i);
	}
		
		System.out.println("End of the code");
	}
		
	}

         
