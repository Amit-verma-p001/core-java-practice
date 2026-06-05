package interview;

public class candyproblem {
    
    public static void main(String[] args) {
        
        int  candyprise = 3;
    int totalmonay =135;
     // candies 
    int totalCandies = totalmonay / candyprise;
    // same value 
     int wrapper = totalCandies;

    //  exchange 
    while(wrapper>=2){
        // 2 wapper ---> 1 newcandy
        int newCandies = wrapper/2;
            // total = total + new can
        totalCandies+=newCandies;
        // waperr --> 5%2 ==> 1 + 5 = 6 wapper reminder wapper 
        wrapper = (wrapper % 2)+ newCandies;
    }
    System.out.println("total candies :"+totalCandies);
    System.out.println("reminder wrapper : "+ wrapper);
    }

}
