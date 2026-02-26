package datastructure;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetExample {

	public static void main(String[] args) {
		
//		//Create an object of HashSet
//		HashSet<String> objBrowsers = new HashSet<String>();
//		objBrowsers.add("Chrome");
//		objBrowsers.add("Edge");
//		objBrowsers.add("Firefox");
//		objBrowsers.add("Chrome");    //Duplicate value
//		
//		System.out.println("===========Displaying values in hashset============");
//		System.out.println(objBrowsers);
//		
//		objBrowsers.remove("Firefox");
//		
//		System.out.println("===========Displaying the updated list of values in hashset============");
//		System.out.println(objBrowsers);
		
		
//		//Create an object of TreeSet 
//		TreeSet<String> objBrowsersTS = new TreeSet<String>();
//		objBrowsersTS.add("Firefox");
//		objBrowsersTS.add("Edge");
//		objBrowsersTS.add("Chrome");
//		objBrowsersTS.add("Firefox");    //Duplicate value
//		
//		System.out.println("===========Displaying values in TreeSet============");
//		System.out.println(objBrowsersTS);
//		
//		objBrowsersTS.remove("Firefox");
//		
//		System.out.println("===========Displaying the updated list of values in TreeSet============");
//		System.out.println(objBrowsersTS);
		
		//Create an object of LinkedHashSet
		LinkedHashSet<String> objBrowsersLHS = new LinkedHashSet<String>();
		objBrowsersLHS.add("Opera");
		objBrowsersLHS.add("IE");
		objBrowsersLHS.add("Firefox");
		objBrowsersLHS.add("Chrome");
		objBrowsersLHS.add("Edge");
		
		System.out.println("===========Displaying values in LinbkedHasSet============");
		System.out.println(objBrowsersLHS);
		
        objBrowsersLHS.clear();
		

		 

	}

}
