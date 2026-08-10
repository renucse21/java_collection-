
class A extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {

            System.out.print(i + " ");
            if (i == 5) {
                JM06.t2.resume();
            }
        }
    }
}

class B extends Thread {

    public void run() {
        for (int i = 11; i <= 20; i++) {

            System.out.print(i + " ");
        }
    }
}

public class JM06 {
       static B t2;
    public static void main(String[] args) {

        
        A t1 = new A();
          t2 = new B();
        t2.start();
        t2.suspend();
        t1.start();
    }
}
