import java.util.*;


public class C010 {
    public static void main(String[] args) {
        // Create an ArrayList with the given elements
       
       ArrayList<Integer> list=new ArrayList<>();
        // [10, 20, 10, 30, 10, 40, 50, 10]
       list.add(10);
       list.add(20);
       list.add(10);list.add(30);list.add(10);list.add(40);list.add(50);list.add(10);


        Iterator<Integer> itLength = list.iterator();
        while (itLength.hasNext()) {
            int  element = itLength.next();
            if (element == 10) {
                list.remove(Integer.valueOf(10));
            }
        }
		Iterator<Integer> itr = list.iterator();
		 while(itr.hasNext()){
            System.out.println(itr.next());
               
		 }
            
		

    }
}