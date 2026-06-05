package thards;

public class Count {
    private int count =0;

//  public  synchronized  void count(){
   public void count() {
     synchronized(this) {
             count++;
     }
   
    }
   public  int getCount(){
        return count;
    }
}
