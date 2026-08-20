import java.util.*;


public class C012 {
    public static void main(String[] args) {
        // Create an ArrayList with the given elements
       
       ArrayList<Integer> duplicates=new ArrayList<>();
	          ArrayList<Integer> unique=new ArrayList<>();

	   
      ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(10,5,6,7,5,10,7,6,4,12,9,8,10));
   // 10,5 ,6,7   only duplicates
   // 4,12,9,8    unique
   
    

        for(int i = 0 ;i<list1.size();i++)
		{	
		     int a = list1.get(i);
			 list1.remove(i);
            if (list1.contains(a) && !duplicates.contains(a)) {
			   duplicates.add(a);  
            }
			if(!list1.contains(a) && !unique.contains(a))
			   unique.add(a);
			 list1.add(i,a);
        }
				Iterator<Integer> itr1 = duplicates.iterator();
				Iterator<Integer> itr2 = unique.iterator();
		 while(itr1.hasNext()){
            System.out.println("duplicates"+itr1.next());
               
		}
		 while(itr2.hasNext()){
            System.out.println("unique"+itr2.next());
               
		}

            
		

    }
}

// 10 5 7 10 12 5