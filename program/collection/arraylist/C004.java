import java.util.*;
class C004
{
     public static void main(String[] args)
     {
         ArrayList<Integer> list1=new ArrayList<>();
         ArrayList<Integer> list2=new ArrayList<>();
         for(int i=0;i<=100;i++){
         if(i%2==0)
         list1.add(i);
         if(i%3==0)
         list2.add(i);
         } 
        /** Iterator<Integer> itr = list1.iterator();
         while(itr.hasNext())
         {
           int a = itr.next();
           if(list2.contains(a))
               System.out.println(a);
         }**/
		 list1.retainAll(list2);
		 for(Integer x : list1)
		 {
			System.out.println(x); 
		 }
		 
     }
}