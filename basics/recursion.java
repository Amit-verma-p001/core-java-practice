package basics;
import java.util.HashSet;

public class recursion {
    static void printNum(int n){
        if (n<0||n==0) {
            System.out.println("enter postive number not 0 or nagitive ");
            return ;
        }
        System.out.println(n);
        printNum(n-1);
    }
    static void printNum2(int n){
        if (n==10){return;}
        System.out.println(n); 
           printNum(n+1); 
    }
    static int printNatureNumSum(int n ,int sum){
        if (n==0) {
            System.out.println(sum);
            return 0;
        }
      sum+=n;
      return printNatureNumSum(n-1,sum);
       
    }
    static void factorial(int num,int fact){
        
        if(num==0 ){
            System.out.println(fact);
            return ;
        }
        fact*=num;
        factorial(num-1, fact);
    }
    static void fabnacciSeries(int a , int b , int nTerm){
        if (nTerm==0) {
            return;
        }
        System.out.println(b);
        int next = a+b;
        fabnacciSeries(b, next, nTerm-1);
    }
    static int nPowerX(int n , int x){
        if (n==0) {
            return 0;
        }
        if (x==0) {
            return 1;
        }
   int x_ =   nPowerX(n, x-1);
   int xPowN =x *x_;
   return xPowN;
    }
    public static void towerOfHenoi(int n , String source , String helper , String destination){
        if(n==1){
            System.out.println("disk "+n+" move "+source+" to "+destination);
            return;
        }
        // step 1
        towerOfHenoi(n-1, source, destination, helper);
        // step2
         System.out.println(" disk "+n+" move "+source+" to "+destination);
        //step 3
        towerOfHenoi(n-1, helper, source, destination);

    }
    static String reverseStr(String str){
        if (str.length() == 1) {
            return str;
        }
        char currChar = str.charAt(0);
        String nextString = reverseStr(str.substring(1));
        return nextString + currChar;
    }
    public static int first = -1;
    public static int last = -1;

    public static void getIndices(String str, char el , int idx){
        if (idx == str.length()) {
           return ; 
        }
        if (str.charAt(idx)==el) {
            if (first == -1) {
                first = idx;
            }
            else {
                last =idx;
            }
        }
        getIndices(str, el, idx+1);
    }
static void moveXInEnd(String str , int  count , int idx,String newString){
    if(idx == str.length()){
        for(int i = 0; i<count;i++){
            newString +='x';
        }
        System.out.println(newString);
         return;
    }
    char currChar = str.charAt(idx);
    if (currChar =='x') {
        count++;
         moveXInEnd(str, count, idx+1, newString);
    }
    else{
        newString +=str;
        moveXInEnd(str, count, idx+1, newString);
    }
}
public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};

public static void printCombination(String str , int idx, String combination){
    if (idx == str.length()) {
        System.out.println(combination);
        return;
    }
    char currChar = str.charAt(idx);
    String mapping = keypad[currChar-'0'];
    for(int i =0; i<mapping.length();i++){
printCombination(str, idx+1, combination+mapping.charAt(i));
    }

}
public static void subsequences(int index , String orgnailString , String subsequencesString){
    if(index == orgnailString.length()){
        System.out.println(subsequencesString);
        return;
    }
    char currentChar = orgnailString.charAt(index);
    // if charactor add 
    subsequences(index+1, orgnailString, subsequencesString+currentChar);
    // if charactor is not add
    subsequences(index+1, orgnailString, subsequencesString);
}
public static void uniqueSubswquence(int index , String orignalStr, String subsequenceStr, HashSet<String> set){
    if (index == orignalStr.length()) 
    {
        if(set.contains(subsequenceStr)) {
            return;
        }
        else{
            System.out.println(subsequenceStr);
            set.add(subsequenceStr);
            return;
        }
    }
    // current characture 
    char currentChar = orignalStr.charAt(index);
    // add new word
    uniqueSubswquence(index+1, orignalStr, subsequenceStr+currentChar, set);
    // not adding new word
    uniqueSubswquence(index+1, orignalStr, subsequenceStr, set);
}
    public static void main(String[] args) {
    //   subsequences(0, "abc", "");
    HashSet<String> set = new HashSet<>();
    uniqueSubswquence(0, "aaa", "", set);
        String str = "2345";
        // printCombination(str, 0, "");

        String name = "xxamitxxverma";
        // moveXInEnd(name, 0, 0, "");
        // String revese = reverseStr(name);
        // System.out.println(revese);
        // towerOfHenoi(2, "source", "helper", "destination");
        // printNum(4);
        // printNum2(8);
        // int sum  = printNatureNumSum(200,0);
        // System.out.println(sum);
        int fact=1;
        // factorial(10,fact);
        int first = 0;
        int second =1;
        // fabnacciSeries(first,second, 20);
        int n = 5;
        int x = 10;
        int output = nPowerX(n, x);
        // System.out.println(output);
    }
}
