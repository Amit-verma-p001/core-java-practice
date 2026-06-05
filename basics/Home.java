package basics;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;
public class Home{
public static void main(String[] args) {
    Scanner userInput = new Scanner(System.in);
    Random random = new Random();

// int age = 20;
// if (age>18) {
//     System.out.println("YOu can voat");
// }
// else{
//     System.out.println("YOu can not voat");
// }
// System.out.println("Welcome Dateing APP ---");
// System.out.print("What is your name : ");

// String nameOfUser = userInput.nextLine().toUpperCase();
// System.out.println("---------");

// System.out.println("enter the gander -");
// String gander = userInput.nextLine();

// System.out.println("---------");
// System.out.println("enter your Gf name : ");
// String grilName = userInput.nextLine().toUpperCase();

// int number = random.nextInt(10)+1;
// System.out.println("loading-----------");
// String day = "";
// switch (number) {
//     case 1:
//         day =("Monday");
//         break;
// case 2:
//      day =("Tuesday");
//         break;
//         case 3:
//    day =("Wednesday");
//         break;
//         case 4:
//        day =("Thurday");
//         break;
//         case 5:
//         day =("Friday");
//         break;
//         case 6:
//         day =("Saturday");
//         break;
//         case 7:
//        day =("Sunday");
//         break;
//     default:
//         System.out.println("Sorry ! "+nameOfUser +"better luck next ! "+grilName+" are not free to go with you ......");
//         break;
// }

// System.out.println("Congratulations  ! "+nameOfUser+" \u2764\uFE0F  "+grilName+" is going with you" +" on "+day);
// System.out.println("enter the number");
// double a = userInput.nextDouble();
// System.out.println("enter secound number");
// double b = userInput.nextDouble();

// System.out.println("enter the number : 1-5");
// System.out.println("1 : + (Addition)");
// System.out.println("2 : - (Subtraction)");
// System.out.println("3 : * (Multiplication)");
// System.out.println("4 : / (Division)");
// System.out.println("5 : % (Modulo or remainder)");
// int output = userInput.nextInt();
// switch (output) {
//     case 1:System.out.println(a + b);
//         break;
//       case 2:System.out.println(a - b);
//         break;
//          case 3:System.out.println(a * b);
//         break;
//          case 4:System.out.println(a / b);
//         break;
//          case 5:System.out.println(a % b);
//         break;
//     default:System.out.println("invaild input ");
//         break;
// // }
// System.out.println("enter number 1 to 12 and got month name ");
// if (userInput.hasNextInt()) {
//     int month = userInput.nextInt();
// switch (month) {
//     case 1:
//         System.out.println("January");
//         break;
//      case 2:
//         System.out.println("February");
//         break;
//          case 3:
//         System.out.println("March");
//         break;
//          case 4:
//         System.out.println("April");
//         break;
//          case 5:
//         System.out.println("May");
//         break;
//          case 6:
//         System.out.println("June");
//         break;
//          case 7:
//         System.out.println("July");
//         break;
//   case 8:
//         System.out.println("Augest");
//         break;
//          case 9:
//         System.out.println("Sept");
//         break;
//          case 10:
//         System.out.println("Oct");
//         break;
//          case 11:
//         System.out.println("Nov");
//         break;
//           case 12:
//         System.out.println("Dec");
//         break;
//     default:System.out.println("Invaild input");
//         break;
// }
// }
// else{
//     System.out.println("Enter the number not String");
// }

// find prime number 
// System.out.print("enter the number ");
// int number = userInput.nextInt();
// boolean isPrime = true;
// if(number<2){
//     isPrime = false;
// }

//     for(int i =2;i<=number/2 ;i++){
//         if (number%i==0) {
//             isPrime = false;
//            break;
//         } 
//     }
//    if (isPrime) {
//     System.out.println("is prime number");
//    }
//    else{
//     System.out.println("not prime ");
//    }
String  str = "amit verma";
String rev ="";
System.out.println(str.length());
for(int i = str.length()-1;i>=0;i--){
    rev+= str.charAt(i);
}
System.out.println(rev);

String rev2 = new StringBuilder(str).reverse().toString();
System.out.println("2nd way: "+rev2);
  
int count = 0;
char[]arr = str.toCharArray();

// for(int i=0 ;i<=arr.length-1;i++){
//    if () {
    
//    }
// }

}

}
