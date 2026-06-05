package interview;

import java.util.Optional;

public class Optinalclass {
    public static Optional<String> getname(){
        String name = "amit Verma";
        String defult ="none";
        String x = null;
        return Optional.ofNullable(x);
    }
    public static void main(String[] args) {
        
           String str3 = null;
        Optional<String> optional=  getname();
     System.out.println(optional.isPresent());
      System.out.println(optional.orElse("values is not prsent " ));
    }
}
