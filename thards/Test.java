package thards;

public class Test {
    public static void main(String[] args) {
    Count ch = new Count();
    MyThread th = new MyThread(ch);
    MyThread th2 = new MyThread(ch);
    th.start();  
        th2.start();
        
        try {
            th.join();
                 th2.join();
        } catch (InterruptedException e) {
        System.out.println(e);
            e.printStackTrace();
        }
  System.out.println(ch.getCount()); 
    }

}
