import java.util.*;
class C006
{
     public static void main(String[] args)
     {
         ArrayList<Integer> list=new ArrayList<>();
         list.add(100);
         list.add(53);
         list.add(3);
         list.add(14);
         list.add(500);
         //Collections.sort(list); Ascending order
         Collections.sort(list,Collections.reverseOrder());
         ListIterator<Integer> itr = list.listIterator();
         while(itr.hasNext()){
            System.out.println(itr.next());
         }
        

     }
}