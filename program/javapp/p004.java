// public class Main extends A
// {
//     void m1(int i)
//     {
//         System.out.println("m1");
//         this.m2(10.5f);
//     }
//     void m2(float a)
//     {
//         System.out.println("m2");
//         super.m2(10.5f);

//     }

//     public static void main(String arg[])
//     {
//         Main obj = new Main();
//         obj.m1(10);
//     }

// }
// class A
// {
//      void m1(int i)
//     {
//         System.out.println("Am1");
//     }
//     final private void check()
//     {
//         System.out.println("check");
//         m1(10);
//     }
//     void m2(float a)
//     {
//         System.out.println("Am2");
//         check();
//     }
// }


class A
{
   
    void m1(float i)
    {
        System.out.println("Am1");
    }

    void m2(float a)
    {
        System.out.println("Am2");
            m1(10.2f);
    }
}

public class P004 extends A
{
    void m1(int i)
    {
        System.out.println("m1");
        this.m2(10.5f);
    }

    void m2(float a)
    {
        System.out.println("m2");
        super.m2(10.5f);
    }

    public static void main(String[] args)
    {
        P004 obj = new P004();
        obj.m1(10);
    }
}
