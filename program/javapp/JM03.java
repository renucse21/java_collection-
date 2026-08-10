class A extends Thread
{
    public void run()
    {
        for(int i =0;i<=10;i++)
        {
            System.out.print(i+" ");
        }
    }
}
class B extends Thread
{
    public void run()
    {
        for(int i =20;i<=30;i++)
        {
            System.out.print(i+" ");
        }
    }
}



public class JM03
{
    public static void main(String[] args) {
        A t1 = new A();
        B t2 = new B();
        t1.start();
        t2.start();
    }
}