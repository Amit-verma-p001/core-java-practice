package basics;
public class mathbasic {
    public static void main(String[] args) {
        int num = 309    ;
     int   count = 0;
    int sum =0;
    int reverse = 0;
        while (num !=0) {
            int digit = num %10;
            reverse= reverse*10 +digit;
            sum+=digit;
            count++;
            // System.out.print(digit+", ");
            num/=10;
        }
        // System.out.println("the total digits : "+count);
        // System.out.println("sum of all digits : "+sum);
        // System.out.println("revese of number : "+reverse);

int number = 30;


    }

}
