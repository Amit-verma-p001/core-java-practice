package basics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class interview {
   public static void main(String[] args) {
    // find frequancy 
    int arr[]={1,4,3,2,46,65,4,3,2,4};
   Map<Integer, Integer> map = new HashMap<>();
      
   for(int i : arr){
    map.put(i,map.getOrDefault(i, 0)+1);
   }
   System.out.println(map);

   // without map 
   Arrays.sort(arr);
   int count = 1;

   for(int i = 1; i<arr.length;i++){
    if (arr[i]==arr[i-1]) {
        count++;
    }
    else{
        System.out.print(arr[i-1]+"->"+count+" ");
        count = 1;
    }

   }
   //last element 
   System.out.println(arr[arr.length-1]+"-->"+count);

   // find the frist the non repacting chartors 
   String str = "swiss";
   // find the frequance 
   Map<Character, Integer> map2 = new HashMap<>();

   for(char i : str.toCharArray()){
       map2.put( i, map2.getOrDefault(i, 0)+1);
   }
// step 2 find  frist non dupate element 
  for( char c : str.toCharArray()){
      if (map2.get(c)==1) {
        System.out.println("first non repacting element :"+c);
        break;
      }
  }

  // anagram chick ? 
  String str1 = "Amit";
    String str2 = "Iamt";
char[] a = str1.toLowerCase().toCharArray();
char[] b = str2.toLowerCase().toCharArray();
Arrays.sort(a);Arrays.sort(b);
String result = (Arrays.equals(a,b))? "anagram":"not anangram";
System.out.println(result);

// removeing spece and spical characotrs 
String exmple = "preetaVerma123!!@gamil.com";
//1 soln
exmple = exmple.replaceAll("[^a-zA-Z0-9]","");
System.out.println(exmple);
// 2nd solutions
String solve ="";
for(char ch : exmple.toCharArray()){
    if (Character.isLetterOrDigit(ch)) {
        solve+=ch;
    }
}
System.out.println("Before-->"+exmple);
System.out.println("After-->"+solve);
   } 

}
