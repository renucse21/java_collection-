abstract  class JMI01 {
    abstract  void m1();
    void m2()
    {
        System.out.print("gggg");
    }
    public static void main(String[] args) {
        JMI01 j = new JMI01() {
            public void m1()
            {
                 System.out.print("fff");
            }
        
        };    
        j.m2();
        j.m1();

    }
    
}
