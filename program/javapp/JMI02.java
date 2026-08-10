interface JMI02 {
    abstract  void m1();
    default void m2()
    {
        System.out.print("gggg");
    }
    public static void main(String[] args) {
        JMI02 j = new JMI02() {
            public void m1()
            {
                 System.out.print("ffmmmmf");
            }
        
        };    
        j.m2();
        j.m1();

    }
    
}
