import java.util.*;


public class C011 {
    public static void main(String[] args) {
        // Create an ArrayList with the given elements
       
       //ArrayList<Integer> list=new ArrayList<>();
      ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(10, 5, 7, 8, 10, 11, 12, 5, 5, 8));

        // Second list
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(15, 10, 7, 5, 10, 5, 12, 10, 10));
		ArrayList<Integer> list3 = new ArrayList<>();


        for(int i = 0 ;i<list1.size();i++)
		{	
            if (list2.contains(list1.get(i)) {
			    list3.add(element); ///sop
                list2.remove(element);
            }
        }
				Iterator<Integer> itr = list3.iterator();
		 while(itr.hasNext()){
            System.out.println(itr.next());
               
		 }

            
		

    }
}

// 10 5 7 10 12 5