package basics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class array {

// public static int[] twoSum (int[]arr , int target){
//         HashMap<Integer,Integer> map = new HashMap<>();
// for(int i = 0 ; i< arr.length;i++){
//         int diff = target -arr[i];
//          if (map.containsKey(diff)) {
//             return new int[]{map.get(diff),i};
//          }
//          map.put(arr[i], i);
//         }
//         return new int[]{-1,-1};
// }
public static int gcd(int a , int b){
        while (b!=0) {
                int temp = b;
                b=a%b;
                a=temp;
        }
    return a;
}
public static int findGcd (int[]arr){
   int result = arr[0];
for(int i : arr){
        result = gcd(result, i);    
}
return result;
}


public static int findMax(int[]arr){
        int max = arr[0];
for(int i= 1; i<arr.length;i++){
        if (arr[i]>max) {
          max = arr[i];  
        }      
}
return max;
}

public static int findMin(int[] arr){
        int min = arr[0];
for(int i= 1; i<arr.length;i++){
        if (arr[i]< min) {
          min = arr[i];
        }   
}
return min; 
}
static void printEven (int[] arr){
        for(int i = 1; i<arr.length;i++){
                if (arr[i]%2 ==0) {
                        System.out.println(arr[i]);
                }
        }
}
static void printOdd (int[] arr){
        for(int i = 1; i<arr.length;i++){
                if (arr[i]%2 !=0) {
                        System.out.println(arr[i]);
                }
        }
}
static void arrRev (int[]arr){
for(int i =arr.length-1 ;i>=0;i--){
      System.out.print(arr[i]+",");
}
}
static void arrRev2(int[]arr){
        int start = 0; int end =arr.length-1;
        while (start<end) {
             int temp = arr[start];
             arr[start] = arr[end];
             arr[end]= temp; 
             start++;
             end--;  
        }
       for(int a: arr){
        System.out.print(a+",");
       }
}
static void arrDuplicate(int[]arr){
        for(int i=1;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                        if (arr[i]==arr[j]) {
                                System.out.println("Duplicate"+ arr[i]);
                        }
                }
        }
}
static boolean isPalindrome(int[] arr){
int[] org = Arrays.copyOf(arr, arr.length);

int start = 0 , end = arr.length-1;
while (start<end) {
        int temp = arr[start];
        arr[start]= arr[end];
        arr[end]=temp;
        start++;
        end--;
}
boolean palidrome = Arrays.equals(arr, org)?true:false;
return palidrome;
}
static boolean ispali(int[] arr){

int i =0;
int j = arr.length-1;
while(i<j){
        if (arr[i]!=arr[j]) {
                return false;
        }
        i++;
        j--;
}
return true;
}
static int[] twoSum(int[]arr,int target){
        HashMap<Integer ,Integer>map = new HashMap<>();
      for(int i =1; i<arr.length;i++){
        int differance = target-arr[i];
        if (map.containsKey(differance)) {
                return new int[]{ map.get(differance),i};
        }
        map.put(differance,i);
      } 
      return new int[]{-1,-1};   
}
static void twoSumAllPairs(int[]arr,int target){
        HashSet<Integer>map = new HashSet<>();
      for(int i =1; i<arr.length;i++){
        int differance = target-arr[i];
        if (map.contains(differance)) {
            System.out.print("("+differance+","+arr[i]+")");
        }
        map.add(arr[i]);
}
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
int arr[]={3,4,-5,3,-5,16,13,12,11,1,-4,3,5,6,4};
int targetNum = 7;
 twoSumAllPairs(arr, targetNum);

// arrRev(arr);
int arr2[]={1,2,1};
boolean palidrome= ispali(arr);

// System.out.println(palidrome);

// arrRev2(arr);

// int max = findMax(arr);
// System.out.println("max value"+max);
// int min = findMin(arr);
// System.out.println("value min"+ min);

// System.out.println("even num of array ");
// printEven(arr);
// System.out.println("odd number");
// printOdd(arr);
// int gcd = findGcd(arr); 
// int gcdnum =gcd(2, 4);

// System.out.println(gcdnum);
// System.out.println(gcd);
//         System.out.print("enter the name of size :");
//         int size = sc.nextInt();
//         System.out.println();
// System.out.print("Enter the name :");
//     String [] names = new String[size];

//     for(int i =0; i<size;i++){
//         names[i]= sc.next();
//     }

//     for(int i =0; i<names.length;i++){
//         System.out.println("name " + (i+1) +" is : " + names[i]);
//     }
// System.out.println("enter the size :");
//  int size = sc.nextInt();
// int [] number = new int[size];
// for(int i =0; i<size;i++){
//     number[i] = sc.nextInt();
// }

// for(int i=0 ;i<number.length;i++){
//     System.out.print(+number[i]+" ");
// }
// int max=number[0];
// int min = number[0];
// System.out.println();
// for(int i=0 ;i<number.length;i++){
//   if (number[i]>max) {
//     max = number[i];
   
//   }
//   if (number[i]<min) {
//     min=number[i];
//   }

// }
//  System.out.println("maximun number is :" +max);
//   System.out.println("minmun number is :" +min);

// second largest 
// int[] arr ={1,34,6,56,43,100,50};
// int max = Integer.MIN_VALUE;
// int second = Integer.MIN_VALUE;

// for(int i =0; i<arr.length; i++){
//     if (arr[i]>max) {
//         second = max;
//         max = arr[i];

//     }
//     else if(arr[i]!=max && second <arr[i]){
//         second = arr[i];
//     }
// }
// System.out.println("Second Largest number "+ second);


// // missing element 1 to n 
// int array[] ={1,2,4,5};
// int n =5;
// int aspectedSiz = n*(n+1)/2;
// int realsum =0;
// for(int i =0;i<array.length ; i++){
// realsum+=array[i];
// }
// int missing = aspectedSiz -realsum;
// System.out.println("Missing element :"+missing);

// two sum 


// int[] result = twoSum(arr, targetNum);

// System.out.println(result[0] + " " + result[1]);
    
}
    }

