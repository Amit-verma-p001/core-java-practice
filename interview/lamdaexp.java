package interview;

public class lamdaexp {
    public static void main(String[] args) {
    //    1 way 
     FunsionalExp student1 = new enginner();
     student1.Student("amit verma");
     // 2 way 

     FunsionalExp stu2 = new FunsionalExp() {
    // fncational interface
        @Override
        public void Student(String name) {
            name = "amit verma";
         System.out.println(name+" is a java developer");
        }
        
     };
     //3 way lamda expression
     FunsionalExp stu3 = (name)->{  name = "amit verma"; System.out.println(name + " is a sinor java developer");};
     stu3.Student("anything");

     
    //  3.2
      FunsionalExp stu4 =
             name ->   System.out.println( " is java developer");

         stu4.Student("amit verma");
    }
}
