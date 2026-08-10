//124.	Create a java application where we have one clas which contains a method m1 which print the values from 1 to 10  than access this resource with two different threads  and it will allow and allow one by one thread (class _ level_locking)

class A {
    public void m1() {
        System.out.println("Method A");
        synchronized (this) {
            for (int i = 1; i <= 10; i++) {
                System.out.println("m1 synchronized " + i);
            }
        }
        for (int i = 11; i <= 20; i++) {
            System.out.println("m1 method " + i);
        }
    }
}






public class JM10 extends Thread {
    public void run() {
            A a = new A();
            a.m1();
        }
    public static void main(String[] args) {
      
        JM10 t1 = new JM10();
        JM10 t2 = new JM10();

        t1.start();
        t2.start();

        
    }
}
