package datastructure;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class MapExample {

	public static void main(String[] args) {
//		//Map is an interface - stores element in key-value pair format
//		//Classes that inherits Map interface - HashMap, TreeMap, LinkedHashMap
//		//HashMap - store elements in random order
//		//TreeMap - store the key in sorted order
//		//LinkedHashMap - store the keys in the order of insertion
//		
//		HashMap<Integer, String> empDtlsHM = new HashMap<Integer,String>();
//		empDtlsHM.put(1, "Sarita");
//		empDtlsHM.put(2, "Parth");
//		empDtlsHM.put(3, "Vanita");
//		empDtlsHM.put(2, "Parth");
//		
//		System.out.println("========Printing the list of all keys===========");
//		for(int i: empDtlsHM.keySet()) {
//			System.out.println(i);
//		}
//			
//			System.out.println("=======Printing the list of all values========");
//			for(String s: empDtlsHM.values()) {
//			System.out.println(s);
//		}
//			System.out.println("========Printing the list of all keys and values=========");
//			for(int i: empDtlsHM.keySet()) {
//				System.out.println("For key: " + i + " the value is " + empDtlsHM.get(i));
//				
//		}
//			System.out.println(empDtlsHM.containsKey(4));
//			System.out.println(empDtlsHM.containsValue("Vivek"));
//			
//			System.out.println("Removing key 2");
//			empDtlsHM.remove(2);
//			
//			System.out.println("==========Printing the list of all keys and their values========== ");
//			for(int i: empDtlsHM.keySet()) {
//				System.out.println("For key: " + i + " the value is " + empDtlsHM.get(i));
//				
//				
//			}
			
//			TreeMap<Integer,String> empDtlsTM = new TreeMap<Integer,String>();
//		
//		    empDtlsTM.put(6, "Ashish");
//			empDtlsTM.put(5, "Amit");
//			empDtlsTM.put(1, "Amit");
//			
//			System.out.println("========Printing the list of all keys========");
//			for(int a: empDtlsTM.keySet()) {
//				System.out.println(a);
//				
//			}
//			
//			System.out.println("========Printing the list of all keys==========");
//			for(int a: empDtlsTM.keySet()) {
//				System.out.println("For key: " + a + "the value is " + empDtlsTM.get(a));
//				
//			}
//			
//			}
//	
//         }
		
		
		LinkedHashMap<Integer,String> empDtlsLHM = new LinkedHashMap<Integer,String>();
		empDtlsLHM.put(10,"Viraj");
		empDtlsLHM.put(8, "Virendra");
		empDtlsLHM.put(11, "Shruti");
		
		System.out.println("========Printing the list of all keys========= ");
		for(int x: empDtlsLHM.keySet()) {
			System.out.println(x);
			
		}
		
		System.out.println("=========Printing the list of all keys and values=========");
		for(int a: empDtlsLHM.keySet()) {
			System.out.println("For key: " + a + "the value is" + empDtlsLHM.get(a));
			

		}
		}
		
}
		
