import java.util.*;
public class p002
{
    String userName;
    String password;
    p002()
    {
        System.out.println("Constructor called");
        this.userName = "abc";
        this.password = "1234";
    }

   

    void display(p002 obj, String userName, String password )
    {
        obj.userName = userName;
        obj.password = password;
    }

    public static void main(String arg[])
    {
        p002 obj = new p002();
        Scanner sc = new Scanner(System.in);
        System.out.println("click on  any number to reset ");
        sc.nextInt();
        System.out.println(obj.userName + " " + obj.password);
       obj.display(obj, sc.next(), sc.next());
        System.out.println(obj.userName + " " + obj.password);

        

       

    }
}