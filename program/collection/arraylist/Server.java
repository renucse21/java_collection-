
//  gentic 
import java.util.*;


public class Server {


	static  ArrayList<String> getRequest(ArrayList<String> al ,int k)
	{
	
	      ArrayList<String>al1 = new ArrayList<>();
		  
		  for(int i= al.size()-1;k>0;i--)
		  {
		      if(!al1.contains(al.get(i)))
			  {
					al1.add(al.get(i));
					k--;
					
				
			  }
			
		}
	     return al1;
	}




    public static void main(String[] args) {
        // Create an ArrayList with the given elements
       
      
	   
	    ArrayList<String> l1 = new ArrayList<>();
	    l1.add("item1");
		l1.add("item2");
		l1.add("item3");
		l1.add("item4");
		l1.add("item5");
	   
	    ArrayList <String>al1 = getRequest(l1,3);
		
		
		      for(String y :al1)
				System.out.println(y);
		
		
		
		

    }
}

