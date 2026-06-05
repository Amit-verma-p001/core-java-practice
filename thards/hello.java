package thards;

public class hello implements Runnable {
    
    @Override
    public void run()  {
        for(int i = 1; i<10 ; i++){
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
                System.out.println(e);
            }
            System.out.println("amitverma");
        }
    }

}
