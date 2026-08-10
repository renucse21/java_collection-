class A {
    A() {
        System.out.println("Constructor is called A");
    }
}
public class java2 extends A {
    java2() {
        super(); // Optional - Java calls it automatically
        System.out.println("Constructor is called B");
    }
    
    public static void main(String[] args) {
        java2 obj = new java2();
    }
}