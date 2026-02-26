package practice;

public class LoopExamples {

	public static void main(String[] args) {
//
////		Do while loop
//		int retryAttempt = 0;
//		do {
//			retryAttempt++;  //increment by 1 (retryAttempt = retryAttempt + 1)
//			System.out.println("Retrying test case execution. Attempt: " + (retryAttempt));
//		}while(retryAttempt < 3);
//
//	
//		// While loop - condition is checked before the execution of the loop body  
//		while(retryAttempt < 3) {
//			retryAttempt++; //increment by 1 (retryAttempt = retryAttempt + 1)
//            System.out.println("Retrying test case execution. Attempt: " + (retryAttempt));
//		}
//            System.out.println("Test case execution completed.");
//	}
//}
	
	
//
////		For loop - used when the number of the iterations is known beforehand
//		for(int retryAttempt = 0; retryAttempt < 3; retryAttempt++);
//			System.out.println("Retrying test case execution. Attempt:" + (retryAttempt + 1));
//	
//			}
//		  
//			System.out.println("Test case execution completed.");
//			}
//			
//			
//		
//        for(int i=0; i<5; i++) {
//        	if(i==2) {
//        		break;
//        	}
//        	System.out.println("Iteration: " + i);
//        	
//        	}
        
        for(int i=0; i<5; i++ ) {
        	System.out.println("Outer loop iteration: " + i);
        	for(int j=0; j<5; j++) {
        	System.out.println("Inner loop iteration: " + j);
        	}
        	System.out.println("---------------");
        	
        	
        }
    	System.out.println("Test case execution completed.");

    	}
	
    	}
	