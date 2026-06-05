package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SreamapiInJava {
  public static void main(String[] args) {
    
   

      Map<String,Integer> empyee = new HashMap<>();
         empyee.put("amit verma", 14000);
           empyee.put("sagar verma", 23000);
          empyee.put("sumit verma", 41000);
           empyee.put(" ankitverma", 32000);
       empyee.put("naresh verma", 42000);

       empyee.entrySet()
       .stream()
       .sorted(Map.Entry.comparingByKey())
      //  .map(entry -> entry.getKey().toUpperCase())
       .forEach(System.out::println);
//  Map.Entry<String , Integer>
//   hightsalery = 
//   empyee.entrySet()
//   .stream()
//   .max(Map.Entry.comparingByValue())
//   .get();
//   System.out.println(hightsalery);
                         



   List<Double> salery = new ArrayList<>();
   salery.add(3900.40);
    salery.add(2900.90);
    salery.add(1900.03);
    salery.add(2900.20);
    salery.add(3400.20);
    double sum = salery.stream()
         .reduce(0.0,Double::sum);
         System.out.println(sum);
   List<String> emp = new ArrayList<>();
   emp.add("amit verma");
   emp.add("loskesh");
   emp.add("anuj");
   emp.add("mohal");
   emp.add("sohan");

emp.stream()
.map(String::toUpperCase)     
.forEach(s->System.out.println(s));       
      //  double higtestSalery =   salery.stream()
      //     .max(Double::compare)
      //     .get();
      //     System.out.println(higtestSalery);
                    //  .filter(n->n%2==0)
           
     
    //   list.stream()
    //   .filter(n->n%2==1)
    //   .sorted()
    //   .map(n->n*1).
    //   forEach(n->System.out.print(n+","));  
// Set<Integer> map = list.stream()
//                    .filter(n -> n%2==0)
//                     .collect(Collectors.toSet());
              
// System.out.println(map);
// Stream<Integer> data = list.stream();
//   Stream<Integer>mapData =data.map(n->n*2);
//         mapData.forEach(n->System.out.print(n+","));
// Stream<Integer> sortedData = data.sorted();
    //   sortedData.forEach( n -> System.out.print(n+","));
            // data.forEach( n -> System.out.print(n+","));  stream is created don;t be use agian   
  }
}
