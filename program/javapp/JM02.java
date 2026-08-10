public class JM02  extends Thread{

    @Override
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println(i+" ");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
     

    public static void main(String[] args){
        JM02 t1 = new JM02();
        t1.start();
       

    }

    
}
