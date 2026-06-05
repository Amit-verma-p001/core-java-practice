package thards;

public class ThreadExp{
   public static void main(String[] args) {
    hello h1 = new hello();
    Thread t1 = new Thread(h1);
    System.out.println(t1.getState());

    t1.start();
 System.out.println(t1.getState().getClass());

      try {
        Thread.sleep(490);
    } catch (InterruptedException e) {
        // TODO Auto-generated catch block
        System.out.println(e);
        e.printStackTrace();
    }
    System.out.println(t1.getState());

    try {
        t1.join();
        System.out.println(t1.getState());
    } catch (InterruptedException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
        System.out.println(e);
    }
    System.out.println(t1.getState()); 
   } 
}
