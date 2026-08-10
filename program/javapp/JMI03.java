interface JMI03 {
    public static void main(String[] args) {
        int a = new JMI03() {
             int m1(int a )
            {
                 System.out.print("M1");
                 return m2("DDD");

            }
             int m2(String d)
            {
                 System.out.print("m2");
                 return m3(44.1f);
            }
             int m3(float d)
            {
                 System.out.print("m3");
                 return 999;
                 
            }

    
        }.m1(2);

        System.out.print(a);
        

    }
    
}
