
//  gentic 
import java.util.*;


public class C013 {
    public static void main(String[] args) {
        // Create an ArrayList with the given elements
       
       ArrayList< ArrayList<Integer> > al =new ArrayList<>();
	   
	    ArrayList<Integer> l1 = new ArrayList<>();
	    l1.add(10);
		l1.add(20);
		al.add(l1);
		
	   ArrayList<Integer> l2 = new ArrayList<>();
	   l2.add(30);
		l2.add(60);
		al.add(l2);
		
		
		for(ArrayList <Integer> x :al)
		{
		      for(Integer y :x)
				System.out.println(y);
		}
		
		
		

    }
}

