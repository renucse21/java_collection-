import java.util.*;
class C001
{
    public static void main(String []arg)
    {
         ArrayList<Integer> al = new ArrayList<>();
         al.add(10);
         al.add(20);
         al.add(30);
         al.add(50);
         al.add(60);

         System.out.println(al);

         al.remove(2);
         System.out.println(al);

        al.set(3, 88);
        System.out.println(al);

    }
}
