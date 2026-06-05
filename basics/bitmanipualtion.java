package basics;
public class bitmanipualtion {
    public static void main(String[] args) {
         int num = 5; 
         int pos = 2;
      int bitmark = 1<<pos;
        //  GET BIt
        int getBit = num & bitmark;
        if (getBit == 0) {
            System.out.println("the bit of position"+pos+" is zero.....");
        }
        else{
              System.out.println("the bit of position "+pos+" is one .....");
        }
        // Set Bit 
       int setBit = num | bitmark;
       System.out.println("the set bit after create new number is :"+setBit);
        //CLEAR BIT
       
         int notOpreationBitMark = ~(bitmark);
         int clearBit = num & notOpreationBitMark;
         System.out.println("clear Bit opreation "+clearBit);
    }
}
