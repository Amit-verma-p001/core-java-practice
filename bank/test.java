package bank;

public class test {
 
 public String name ;
 public String email;
 public String address;
private String accountnumber;
private String pincode;

public String getAccoundnumber(){
    return this.accountnumber;
}

public void setAccountnumber(String acc){
    this.accountnumber =acc;
}
public String getPincode(){
    return this.pincode;
}
public void setPincode(String pin){
     this.pincode =pin;
}
// Account(String name , String account , String pin){
//     this.accountnumber =account; 
//    this.name = name; 
//    this.pincode   =pin;
// }
public void info(){
       System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Email: " + email);
}
}
   
    

