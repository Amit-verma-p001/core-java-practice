package thards;

public class Main {
    public static void main(String[] args) {
        lockthrad bankaccount = new lockthrad();
        Runnable task = new Runnable() {
            @Override
            public void run() {
             bankaccount.withdraw(40);
            }
        };
        Thread thread1 = new Thread(task,"thread 1 :");
          Thread thread2 = new Thread(task,"thread 2 :");
          thread1.start();
          thread2.start();
    }
}
