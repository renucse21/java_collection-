
// 122.	Create a java application where we createteo custom defined threads Frist thread had to print  A to Z  and second in the thread  a-z .(note – Letters from A to G after that  a to g after that print reming h to z
import java.util.*;
class A extends Thread {

    public void run() {
        for (char i = 'A'; i <= 'Z'; i++) {
            System.out.print(i + " ");
            if (i == 'G') {
                JM07.t1.suspend();
                JM07.t2.resume();
            }
        }
        JM07.t2.resume();
    }
}

class B extends Thread {

    public void run() {
        for (char i = 'a'; i <= 'z'; i++) {
            System.out.print(i + " ");
            if (i == 'g') {
                JM07.t1.resume();
                JM07.t2.suspend();
            }
        }

    }
}




public class JM07 {

    static A t1;
    static B t2;

    public static void main(String[] args) {
        t1 = new A();
        t2 = new B();
        t1.start();
        t2.start();
        t2.suspend();
    }
}
