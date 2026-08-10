/** Create an ArrayList<String> containing:

Java
Python
C
JavaScript
React

Print all elements using Iterator.  **/


import java.util.*;

class C007 
{
   public static void main(String[] args)
   {
      
       ArrayList<String> list=new ArrayList<>();
        
       list.add("Java");
       list.add("Python");
	list.add("C");
	list.add("JavaScript");
        list.add("React");
       

	System.out.println("\n--- Elements with Length > 4 ---");
        Iterator<String> itLength = list.iterator();
        while (itLength.hasNext()) {
            String element = itLength.next();
            if (element.length() > 4) {
                System.out.println(element);
            }
        }

   }
}
