import java.util.*;
class C003 
{
     public static void main(String[] args)
     {
         ArrayList<Integer> list=new ArrayList<>();
         for(int i=0;i<=100;i++)
         list.add(i);
         Iterator<Integer> itr = list.iterator();
         while(itr.hasNext()){
            System.out.println(itr.next());
          if (itr.hasNext()) {
                itr.next();       // skip next element
            }
         }
     }
}