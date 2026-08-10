public class JM01 extends Thread {
    public static void main(String[] args) {
        JM01 t1 = new JM01();
        JM01 t2 = new JM01();
        JM01 t3 = new JM01();

        System.out.println(t1.getName()+" "+t1.isAlive());
        System.out.println(t2.getName()+" "+t2.isAlive());
        System.out.println(t3.getName()+" "+t3.isAlive());

        System.out.println(t1.getName()+" "+t1.getPriority());
        System.out.println(t2.getName()+" "+t2.getPriority());
        System.out.println(t3.getName()+" "+t3.getPriority());

        t1.setName("hi");
        t2.setName("hello2");
        t3.setName("hello3");
        t1.setPriority(3);
        t2.setPriority(9);  
        t3.setPriority(7);

        t1.start();
        t2.start();
        t3.start();

        System.out.println(t1.getName()+" "+t1.isAlive());
        System.out.println(t2.getName()+" "+t2.isAlive());  
        System.out.println(t3.getName()+" "+t3.isAlive());

        System.out.println(t1.getName()+" "+t1.getPriority());
        System.out.println(t2.getName()+" "+t2.getPriority());  
        System.out.println(t3.getName()+" "+t3.getPriority());
    }
}
