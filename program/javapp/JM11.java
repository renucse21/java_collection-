
/////125.	Create a Java application to simulate a Bus Seat Reservation System using Class-Level Locking.
/// 
/// 
/// 
///
/// 
class  Account
{
    double balance=10000;
    synchronized double withdraw(double amount)
    {
        if(balance<amount)
        {
           
            System.out.println("insufficient balance wait for deposit" );
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
         balance=balance-amount;
        System.out.println("withdrawn amount "+balance);
        return balance;
    }
    synchronized void deposit(double amount)
    {
        balance=balance+amount;
        System.out.println("deposited amount "+balance);
        notify();
    }
}

class A extends Thread {
    static Account x;
     A(Account a)    {
        x=a;
     }
    public void run() {
        x.withdraw(15000);  
    }
}

class B extends Thread {
    static Account x;
     B(Account a)    {
        x=a;
     }
    public void run() {
        x.deposit(10000);  
    }   
}

class JM11  {
    
 
    public static void main(String[] args) {
        Account a=new Account();
        A t1=new A(a);
        B t2=new B(a);
        t1.start();
        t2.start();
       

    }
}