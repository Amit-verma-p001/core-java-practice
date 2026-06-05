package basics;
import bank.test;
     class Students {
         String name ;
         int rollno;
         String stuclass ;

         Students(String name , int rollno , String stuclass){
               this.name=name;
            this.stuclass =stuclass;
            this.rollno =rollno;
            System.out.println("this is consturese");
         }
         Students(Students s2){
            this.name=s2.name;
            this.stuclass = s2.stuclass;
            this.rollno = s2.rollno;
         }
    public void StudentInfo(){
        System.out.println(this.name);
        System.out.println(this.rollno);
        System.out.println(this.stuclass);
    } 
}

// inhertance?
class Animal{
    void eat(){
        System.out.println("Animal eating food");
    }
}
class Dog extends Animal{
    @Override
    void eat(){
            System.out.println("eating food ");
    }
    void night(){
        System.out.println("Dog was barking ...Bhauuu bhauuuu");
    }
    void day(){
        System.out.println("DOg was eating ....throwing chapates");
    }
}
//polymorphism 
class mathodsOops{
    int sum (int a , int b){
        return a+b;
    }
    
    int sum (int...a){
        int sum = 0;
        for(int i :a){
            sum +=i;
        }
        return sum;
    }
}
// abstract class
abstract class  Animals {
abstract void sound();
    abstract void eat();
    abstract void noOflegs();
    abstract void name();
}
 class Cat extends Animals {

    @Override
    void sound() {
    System.out.println("Meuuu meuuuu");
    }

    @Override
    void eat() {
       System.out.println("eating like foods are fesh , meet etc");
    }

    @Override
    void noOflegs() {
   System.out.println("4 legs");
    }

    @Override
    void name() {
System.out.println("name is belood");
    }

    
}
public class OOps {
    public static void main(String[] args) {
      bank.test account = new bank.test();
      account.name = "amit verma";
      account.address ="mahiyawali";
      account.email ="amit.nokhwal@gamil.com";
      account.info();
      account.setPincode("ewee");
      System.out.println(account.getPincode());
      System.out.println();
        Students s1 =new Students("amit verma",34,"BCA 3rd");
         Students s2 = new Students(s1);
        s2.StudentInfo();
        Dog laterganko = new Dog();
        laterganko.eat();
        laterganko.night();
        laterganko.day();
    mathodsOops k = new mathodsOops();
   int sumOfNnumberOfInput= k.sum(4,4,3,3,3,39,2,4,2,2,4,4,3,3,4,4,3,68,2,3,444,2,9,2,4);
   System.out.println(sumOfNnumberOfInput);
    }
}
