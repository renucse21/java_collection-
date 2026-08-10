import java.util.*;
class C002 
{
     public static void main(String[] args)
     {
         ArrayList<Integer> list=new ArrayList<>();
         list.add(1);
         list.add(2);
         list.add(3);
         ListIterator<Integer> itr = list.listIterator();
         while(itr.hasNext()){
            System.out.println(itr.next());
         }
         while(itr.hasPrevious()){
            System.out.println(itr.previous());
         }

     }
}