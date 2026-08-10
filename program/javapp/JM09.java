 class A{

    static synchronized  void m1()

              {
                for(int i=1;i<=10;i++)
                {
                    System.out.println("m1 method"+i);
                }
              }

}


public class JM09 {
      

      public void run()
      {
          A a = new A();
          a.m1();
      }
   
    public static void main(String[] args) {
          
        JM09 t1 = new JM09();
        JM09 t2 = new JM09();
        

        t1.start();
        t2.start();
     
    }

    
}
