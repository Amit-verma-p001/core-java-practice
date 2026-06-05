package thards;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import basics.pretical.b;

public class lockthrad {

    private double balance = 100;
private final Lock lock = new ReentrantLock();

public  void withdraw(int amount){
    System.out.println(Thread.currentThread().getName()+"attempting to withdrow "+amount);
    try {
        if (lock.tryLock(1000 ,TimeUnit.MILLISECONDS)) {
            if (balance>=amount) {
          try {
            System.out.println(Thread.currentThread().getName()+"procedding with withdrow.......");
            Thread.sleep(3000);
            balance-=amount;
             System.out.println(Thread.currentThread().getName()+"sucessfully withdrowal : remaining balance : "+balance);
            }
            catch (Exception e) {
                Thread.currentThread().interrupt();
            e.printStackTrace();
          }  finally{
            lock.unlock();
          }
          } 
           else{
         System.out.println(Thread.currentThread().getName()+"insufficient balance "+balance);
         }
        }
        else{
             System.out.println(Thread.currentThread().getName()+"could not acqurie the lock ! will try agian later "); 
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.out.println("error accord ....");
        e.printStackTrace();
    }
}

    // public synchronized void withdraw(int amount){
    //  System.out.println(Thread.currentThread().getName()+"attempting to withdrow "+amount);
    //     if(balance>=amount){   
    //   System.out.println(Thread.currentThread().getName()+"procedding with withdrow.......");
    //   try {
    //     Thread.sleep(3000);
    //   } catch (InterruptedException e) {
    //     e.printStackTrace();
    // }
    //    balance-=amount;    
    //   System.out.println(Thread.currentThread().getName()+"sucessfully withdrowal : remaining balance : "+balance);
    //     }
    //     else{
    //     System.out.println(Thread.currentThread().getName()+"insufficient balance "+balance);
    //     }
    // }
    public static void main(String[] args) {
        
    }
}
