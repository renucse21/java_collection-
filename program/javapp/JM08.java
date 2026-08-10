// 123.	Create a java application where we have one clas which contains a method m1 which print the values from 1 to 10  than access this resource with two different threads  and it will allow and allow one by one thread (object_level_locking)
class A{

     synchronized  void m1()

              {
                for(int i=1;i<=10;i++)
                {
                    System.out.println("m1 method"+i);
                }
              }

}



public class JM08 extends Thread {

      static A a = new A();

      public void run()
      {
          a.m1();
      }
   
    public static void main(String[] args) {
          
        JM08 t1 = new JM08();
        JM08 t2 = new JM08();
        JM08 t3 = new JM08();

        t1.start();
        t2.start();
        t3.start();
    }
}