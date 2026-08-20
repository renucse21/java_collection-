
//  gentic 
import java.util.*;


public class C014 {
    public static void main(String[] args) {
        // Create an ArrayList with the given elements
       
      
	   
	    ArrayList<Integer> l1 = new ArrayList<>();
	    l1.add(4);
		l1.add(8);
		l1.add(1);
		l1.add(2);
		l1.removeIf(x-> x%4 ==0);
		
	
		
		
		
		      for(Integer y :l1)
				System.out.println(y);
		
		
		
		

    }
}

