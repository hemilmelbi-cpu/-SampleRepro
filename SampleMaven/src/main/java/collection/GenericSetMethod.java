package collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class GenericSetMethod {

	public static void main(String[] args) {
		
		 Set<String> a = new HashSet<>();
	 //add()
		    a.add("Red");
	        a.add("Blue");
	        a.add("Green");
	        System.out.println("Set A : " + a);
	        
	        Iterator<String> it = a.iterator();

	        while (it.hasNext()) {
	            System.out.println(it.next());
	        }

	        System.out.println(a);
	        
	        
	        
	        //addAll()
	        
	        Set<String> b = new HashSet<>();   
	        b.add("Black");
	        b.add("White");

	        b.addAll(a);    
	        System.out.println("Set B after addAll(): " + b);
	        
	        System.out.println(a.contains("Blue"));
	        
	        
	        System.out.println(b.containsAll(a)); 
	        System.out.println(a.isEmpty()); 
	        a.remove("Green");
            System.out.println("After remove(): " + a);
	        b.removeAll(a);
	        System.out.println("After removeAll(): " + b); 
	        System.out.println("Size of Set A : " + a.size());
	        
	        a.clear();
	        System.out.println("After clear(): " + a);
	        
	        
	        
	        
	}

}
