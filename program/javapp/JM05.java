class A extends Thread
{
    public void run()
    {
        for(int i =1;i<=10;i++)
        {
            System.out.print(i+" ");
        }
    }
}

class B extends Thread
{
    public void run()
    {
        for(int i =11;i<=20;i++)
        {
            System.out.print(i+" ");
        }
    }
}

class C extends Thread
{
    public void run()
    {
        for(int i =21;i<=30;i++)
        {
            System.out.print(i+" ");
        }
    }
}



public class JM05 {
    public static void main(String[] args) throws InterruptedException {
      
            A t1 = new A();
            B t2 = new B();
            C t3 = new C();
            t1.start();
            t1.join();
            t2.start();
            t2.join();
            t3.start();
            t3.join();
    }
    
}
