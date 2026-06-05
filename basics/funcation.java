package basics;
import java.util.Scanner;

public class funcation {
    // public static int findFactorail(int num ){
    //     if (num<1) {
    //         return 1;
    //     }
    //     int fact =1;
    //     for(int i =1; i<=num;i++){
    //         fact*=i;
    //     }
    //     return fact;
    // }
// public static int multiyply(int a , int b){
//     return a*b;
// }
public static double average(double a , double b , double c ){
    return (a+b+c)/3;
}
public static void sumOdd(int num){
    if (num<0) {
        System.out.println("enter right value minimum greater then 2");
    }
   int sum =0;
    for(int i=0;i<=num;i++ ){
        if (i%2!=0) {
          sum+=i;
        }   
    }
      System.out.println(sum);
}
public static void greaterNum(int num1,int num2){
    if (num1==num2) {
        System.out.println("both are equal , your number is : "+num1);
    }
    else if(num1>num2){
        System.out.println("your first number is greater : "+num1);
    }
    else{
        System.out.println("second number is greater : "+num2);
    }
}
public static double countCircumferenceOfCircle(int r){
    if (r<0) {
        System.out.println("the redius can't be in nagtive");
    }
    double pi = 3.14;
    double circumferenceOfCirle = 2 * pi * r;
    return circumferenceOfCirle;
}
public static void canVote(int age){
    if(age<0){
        System.out.println("age can not be nagitive");
    }
    if(age>=18){
        System.out.println("you can vote ");
    }
    else{
        System.out.println("you can't be vote ");
    }
}
public static void userNumber(int num){
    if (num==0) {
        System.out.println("your number is zero");
    }
    else if (num<0) {
        System.out.println("your number is nagitive...");
    }
    else{
        System.out.println("your number is postive...");
    }
}
public static double xPowern(double num , double power){
    if(power==0){
        return 1;
    }
    if(num==0){
        return 0;   
    }
    double result = 1;
    for(int i =1; i<=power;i++){
        result *=  num;
    }
    return result;
}
public static void fibonacci( int num ){
    if (num<0) {
       System.out.println("enter menimun 1 value"); 
       return;
    }
    if (num==0) {
        System.out.println(0);
        return;
    }
    if (num==1) {
        System.out.println(1);
        return;
    }
    int a =0;
    int b = 1;
    System.out.println(a+" "+b);
    for(int i =2; i<num;i++){
        int next = a+b;
         System.out.print(" "+next);
        a=b;
        b=next;
    }
   
}
static int  findSmall(int a , int b){
    if (a==b) {
        return a;
    }
    if (a>b) {
        return b;
    }
    else{
        return a;
    }
}

static void findGcd(int a , int b){
 int min = findSmall(a, b);
int result = 1;
 for(int i= min ; i>=1;i--){
    if (a%i==0 && b%i==0) {
        result = i;
        break;
    }
   
 }
 System.out.println("Gcd is ="+result);
}
    public static void main(String[] args) {
        // int number = findFactorail(3);
        // System.out.println(number);
        Scanner sc = new Scanner(System.in);
        // System.out.print("enter your first number :");
        // int num1 = sc.nextInt();
        // System.out.print("enter the second number: ");
        // int num2 = sc.nextInt();
        // // int product = multiyply(num1, num2);
        // System.out.print("enter the third number");
//         int num3 = sc.nextInt();
// double product = average(num1, num2, num3);
        // System.out.println(product);
        // int a = 10;
        // for(int i=1; i<=a;i++){
        //     if (i%2 != 0) {
        //         System.out.println(i);
        //     }
         // }
        // System.out.print("enter your first number :");
        //  int num1 = sc.nextInt();
        //  System.out.print("enter the  number: ");
        //  int num1 = sc.nextInt();
                   System.out.print("enter the  number : ");
         int num1 = sc.nextInt();
           System.out.print("enter the  number : ");
         int num2 = sc.nextInt();
            //   sumOdd(num1);
            // greaterNum(num1, num2);
            // double circumferenceOfCrile = countCircumferenceOfCircle(num2);
            // System.out.println(circumferenceOfCrile);
            // canVote(num2);
// // userNumber(num2);
// double xpowern =xPowern(num1, num2);
// System.out.println(xpowern);
// fibonacci(num2);3
findGcd(num1, num2);
            // do{
            //    System.out.println("enfinty loop");
            // }while(true);
    }
}
