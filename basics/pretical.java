package basics;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import thards.hello;
public class pretical {

      public class poliform{
       static  int num;
      static  int num2;
    int sum(int a, int b){
        num = a;
        num2 =b;
        return a+b;
     }
     int  sum(int a ,int b ,int c){
           return a+b+c;
       } 
    }

 public class b extends poliform{
     int sum (int a , int b ){
        return a+b;
     }
 }
    public static void main(String[] args) {
        pretical p = new pretical();
        pretical.poliform obj = p.new poliform();
        pretical.b obj2 = p.new b();
      int sum2=   obj2.sum(40, 30);
    System.out.println("sum :"+sum2);
       int sum =  obj.sum(49, 4);
   System.out.println("sum :"+sum);
        hello th = new hello();
        Thread t = new Thread(th);
        t.start() ;
        // //  revese string 
        // String name = "amit kumar";
        // String rev ="";

        // for(int i = name.length()-1; i>=0; i--){
        //       rev +=name.charAt(i);
        // }
        // System.out.println(rev);
    //     String str ="amit kumar preeta verma";
    //   String[] arr =   str.split(" ");
    //   for(String i : arr){
    //     System.out.print(i +",");
    //   }

    //     String str ="amit kumar preeta verma";
    //     char[]arr = str.toCharArray();
    //     int start = 0;
    //     int end = arr.length-1;
       
    //     while (start < end) {
    //         char temp = arr[start];
    //         arr[start] = arr[end];
    //        arr[end] = temp;
    //         start++;
    //         end--;
    //     }
    //     System.out.print(new String(arr));

    // String str ="amit verma preeta jaan meri";
    // String[] arr = str.split(" ");
      
    //     String revese = "";
    //     for(int i = arr.length-1 ; i>=0;i--){
    //         revese += arr[i] + " ";
    //     }
    //     System.out.println(new String(revese));
   
String str = "amit verma ";
String rev ="";
for(int i = str.length()-1; i>=0;i--){
    rev += str.charAt(i);
}
// System.out.println("Orignal string "+str);
// System.out.println(" Reverse string "+rev);
String str2 = "madam";
Boolean ispali = isPalidrome(str2);
// // hollow rectagnle 
int row = 5;
int col = 4;
for(int i = 1 ; i<=row; i++){
    //star
    for( int j = 1 ; j<= col ;j++){
        if (j==col || j==1 || i ==row || i==1) {
               System.out.print("*"+" "); 
        }
        else{
            System.out.print(" "+" ");
        }
    }
    // star 
   
    System.out.println();
}
for(int i = 1 ; i<=row; i++){
    int space = row -i;
     for(int j = 1;j<=space;j++){
        System.out.print(" ");
    }
    int star = 2*i-1;
    for(int j = 1;j<=star;j++){
        System.out.print("*");
    }
    
    System.out.println();
}
// count the vowals in string 
String string = "APmiteeta";
char[] charArr = string.toLowerCase().toCharArray();
int count=0;
for(char a : charArr){
    if("aeiou".indexOf(a)!=-1) {
        count++;
    }
}
System.out.println("vowals in string :"+count);
// int count =0;
// for(int i = 0 ; i<=charArr.length-1; i++){
//     if(charArr[i]=='a' ||charArr[i]=='A' ||charArr[i]=='e' ||charArr[i]=='E' ||charArr[i]=='i' ||charArr[i]=='I' ||charArr[i]=='O' ||charArr[i]=='o' ||charArr[i]=='u' ||charArr[i]=='U'){
//         count++;
//     }
// }
// System.out.println("count vowals : "+count);
// System.out.println(ispali);

// // fiboncci series 
// int elements = 5;
// int first = 0;
// int second = 1;
// System.out.print("fiboncci series : ");
// System.out.print(first + ","+second+",");
// for(int i = 3; i<= elements ; i++){
//     int next = first + second;
//     System.out.print(next+ ",");
//     first = second ;
//     second = next ; 
// }
// remove dulicate
int[] arr = {2,4,5,3,2,1,5,56,7,3,3,2,8,3,2,4,24,3};
Arrays.sort(arr);
// System.out.print(arr[0]+",");
// for(int i=1;i<arr.length;i++){
//     if (arr[i]!=arr[i-1]) {
//         System.out.print(arr[i]+",");
//     }
// }
// Set<Integer> set = new HashSet<>();
// for(int i : arr){
//     set.add(i);
// }
// System.out.println(set);
// two sum problem 
// int[] arr2 = {2,4,5,3,2,1,5,56,7,3,3,2,8,3,2,4,24,3};
// int[] arr3 = {1,5,8,10,-1,5,12,-2,2};
// int target = 10 ; 

// for(int i = 0 ; i<arr3.length;i++){
//     for(int j = 0 ; j<i; j++){
//         if (arr3[i]+arr3[j]==target) {
//             // System.out.println(arr3[i]+","+arr3[j]);
//             return;
//         }
//     }
// }

int[] arr1 = {1,5,8,10,-1,5,1,2,-2,2};
int target= 3;
Set<Integer> set = new HashSet<>();
   for(int i : arr1){
    int diffrence = target -i;
    if (set.contains(diffrence)) {
        System.out.println(diffrence+","+i);
    }

     set.add(diffrence);
   }
   // sorting of array 
   for(int i = 0; i<arr1.length-1; i++){
          for(int j = 0; j<arr1.length-1-i; j++){
            if (arr1[j]>arr1[j+1]) {
                int temp = arr1[j];
                  arr1[j] = arr1[j+1];
                  arr1[j+1] = temp;
            }
        }
   }
   System.out.println(Arrays.toString(arr1));
   
   for(int i : arr1){
    System.out.print(i+",");
   }

//    System.out.println(set);
}
    public static boolean isPalidrome(String str){
        String org = str;
        char[] strArr = org.toCharArray();
        int start = 0; 
        int end = strArr.length -1;
        while (start < end) {
          char temp = strArr[start];
            strArr[start] = strArr[end];
            strArr[end] =temp;
            start++;
            end--;
        }
        String revese = new String(strArr);
  boolean palidrome = (org.equals(revese))?true : false;
                return palidrome;
    }

  
}
