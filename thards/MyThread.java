package thards;

public class MyThread extends Thread {
    private Count count;

    public MyThread(Count count){
        this.count = count;

    }
    @Override
    public  void run() {
        for(int i=0 ; i<10000;i++){
            count.count();
        }
    }
}
