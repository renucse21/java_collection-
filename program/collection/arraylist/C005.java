import java.util.*;
class C005
{
     public static void main(String[] args)
     {
         ArrayList<Integer> list=new ArrayList<>();
         for(int i=0;i<=100;i++){
         if(i%2==0)
         list.add(i);
         } 
         for(int x:list){
               System.out.println(x);
         }
     }
}