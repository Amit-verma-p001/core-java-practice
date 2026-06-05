package streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class first {
    public static void main(String[] args) {
        // without strem 
        List<Integer> list = Arrays.asList(1,24,3,5,4,3,3,32,2,4,33,4,3,5,4,3);
          List<Integer> list2 = new  ArrayList<>();
          for (Integer integer : list) {
            if (integer %2 ==0) {
               list2.add(integer);
            }
          }
          System.out.println(list2);
    }
}
