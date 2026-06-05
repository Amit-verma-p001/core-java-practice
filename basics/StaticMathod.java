package basics;
 class College {
 static String collegename ="IIT Bomboy";
String name ;
String course;
double age;
String fathername;
String mothername;


 void info (String name ,String course, double age,String fathername , String mothername){
this.age =age;
this.course = course;
this.name = name;
this.mothername = mothername;
this.fathername = fathername;

 }
 
    void show(){
System.out.println("---------Info oF Student ------------");
System.out.println("-----WELCOME TO THE "+collegename+"-----");
System.out.println("Student Name is : "+name +" Persuing "+course +" and Age is : " + age);
System.out.println("Father name is : "+ fathername);
System.out.println("mother's name : "+mothername);
System.out.println("--------------------------------------");
    }
}
public class StaticMathod {
   public static void main(String[] args) {
    College stu1 = new College();
    stu1.info("amit verma", "BCA 3rd Year", 20, "Ramesh kumar", "Santosh");
stu1.show();
   College stu2 = new College();
    stu1.info(" Ankit ", "BA 3rd Year", 20, "amitverma", "sumirta");
stu1.show();
   }
}
