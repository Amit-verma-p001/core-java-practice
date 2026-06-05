package thards;


import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import basics.pretical;

public class ReentrantlockExp {

    private final Lock lock = new  ReentrantLock();

  public  void outermathod(){
     lock.lock();
     try{
        System.out.println("outer methods");
        innermathod();
     }finally{
        lock.unlock();
     }
     }
     public void innermathod(){
        lock.lock();
        try{
            System.out.println("inner mathods");

        }finally{
            lock.unlock();
        }
     }
     public static void main(String[] args) {
        ReentrantlockExp exmp = new ReentrantlockExp();
        exmp.outermathod();
     }
    }

