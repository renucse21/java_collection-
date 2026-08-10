import java.util.*;
class p003
{
   static Scanner sc = new Scanner(System.in);
             
            p003()
            {
                System.out.println("Constructor called");
            }
            p003(int t)
            {
                this();
                System.out.println("Constructor with parameter called iNt");
            }
            p003(String s)
            {
                this(sc.nextInt());
                System.out.println("Constructor with parameter called String");
            }


            public static void main(String[] args) {
               new p003 (sc.next());
            }
     
}