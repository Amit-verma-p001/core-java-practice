package basics;
public class stringmethods {
   public static void main(String[] args) {
    String str ="amit , sagar, preeta , naresh";
    String[] arr =str.split(",");

    for(String s : arr){
        // System.out.println(s); 
    }
    String str2 ="amit verma";
    str.toUpperCase();
    System.out.println(str2); 
   } 
}
