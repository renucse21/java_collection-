
class A extends Thread {

    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (Thread.currentThread().getName().equals("Thread1")) {
                if (i % 3 == 0) {
                    System.out.print(i + " ");
                }
            }
            else if(Thread.currentThread().getName().equals("Thread2"))
            {
                if(i%4==0)
                System.out.print(i+" ");
            }
        }
    }
}

public class JM04 {

    public static void main(String[] args) {
        A t1 = new A();
        A t2 = new A();
        t1.setName("Thread1");
        t2.setName("Thread2");
        t1.start();
        t2.start();
    }

}
