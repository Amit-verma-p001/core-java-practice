package projects;

import java.util.Scanner;

public class typeingTestGame {
    public static void accurecyCount(String sentance , String userInput){
       double charactors = 0;
       int minlength =Math.min(sentance.length(),userInput.length());
  double total_charactors = Math.max(sentance.length(), userInput.length());
for(int  i =0;i< minlength ;i++){
  if (sentance.charAt(i) == userInput.charAt(i)) {
    charactors++;

  }
}
double percentage =(charactors/total_charactors)*100;  
System.out.println("Your total accuery :"+percentage+"%");
    }
    public static void main(String[] args) {
        String sentence = "Hello how are you man ?";
        System.out.println("Welcome the typeing speed test application");
        System.out.println("Write following sentence ...\n"+sentence+"\n");
       
        Scanner input = new Scanner(System.in);
        long start_time = System.currentTimeMillis();
        String user_sentence = input.nextLine();
        long end_time = System.currentTimeMillis();
        long total_time = end_time- start_time;
        double second = total_time/1000.0; // change in seconds 
       double words = sentence.split(" ").length;
         double wpm = (words/second)*60;
         System.out.println("your total words per minute : "+ wpm);
         System.out.println("You take total time in "+second + " Seconds");

         if (sentence.equals(user_sentence)) {
            System.out.println("Wow ! Your accurecy is 100 % ");
         }
         else{
            // System.out.println("accurecy is below 100 %");
            accurecyCount(sentence, user_sentence);
         }
    }
}
