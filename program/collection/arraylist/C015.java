
//  gentic 
import java.util.*;


public class C015 {


    public static void main(String[] args) {
        // Create an ArrayList with the given elements

	    ArrayList<Integer> l1 = new ArrayList<>();
	    l1.add(10);
		l1.add(5);
		l1.add(4);
		l1.add(6);
		l1.add(11);l1.add(14);
		l1.add(17);l1.add(8);
		l1.add(9);l1.add(11);l1.add(6);
	   
	   
	   int p1 =0;
	   int p2 =0;
	   int c=0;
	   while(!l1.isEmpty())
	   {
	         int a  = l1.remove(0);
			 if(c%2==0)
			 {
			      p1 =a+p1;
				  		System.out.println("p1"+p1);
			 }	
			 else
			 {
			     p2 = a+p2;
				 System.out.println("p2"+p2);
			 }
			 c++;
			 if(a%2==0)
			 {
			     Collections.reverse(l1);
			 }
	   }
		      

		System.out.println(p1-p2);
		
		
		

    }
}

