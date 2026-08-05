package collection;

import java.util.ArrayList;
import java.util.List;

public class ForEachLoop {

	public static void main(String[] args) {
		
		  int a[] = {1,2,3,4,5};
		  //for(datatype variable: array/collectionname)
		  for(int b:a)
		  {
			  System.out.println(b);
		  }
		  //generic
		  
		  List <String>s= new ArrayList<String>();
		  s.add("balck");
		  s.add("blue");
		  for(String c : s)
		  {
			  System.out.println(c);
		  }
		  //non generic
		  
		  List  s1= new ArrayList ();
		  s1.add("hi");
		  s1.add(1);
		  for(Object o:s1)
		  {
			  System.out.println(o);
		  }
		  
	}

}
