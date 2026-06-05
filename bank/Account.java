package bank;



public class Account {
    public String name ;
    public String work;
private static double amount=500;
static String bankName;

// info
public void info(String name , String work , double amount){
this.name = name;
this.work = work;
this.amount = amount;
System.out.println("your name  is "+name);
System.out.println("your job :"+work);
System.out.println("your current balance  :"+amount);
}
   // deosite
   public static double deposideAmmount(double deosite){
    if (deosite<=0) {
    System.out.println("Check your Value ! Try Again with right vlaue");
    }
    else{
        System.out.print("suessfully deposite values: ");
    }
     return  amount+=deosite;
   }
   // check balance 
   public static void chackBalance(){
      System.out.println("your current balance is :"+amount);
   }
   // withdrow
   public static void  withdrowBalance(double withdrow){
      if (withdrow<=0) {
       System.out.println("Plase Checking your withdrow ammount agian !");
      }
      if (amount >=withdrow) {
        amount-=withdrow;
        System.out.println("you withdrow successfully :"+withdrow);
      }
      else{
        System.out.println("please chack your ammount ");
      }
   }

  public double getAmount() {
      return amount;
  }
//   public void setAmount(double amount) {
//       this.amount += amount;
//   }
  public static void main(String[] args) {
    Account myAccount = new Account();
    Account.bankName ="SBI";
    myAccount.info("Amit verma","java developer", amount);
    deposideAmmount(-394);
    deposideAmmount(5040);
      chackBalance();
     withdrowBalance(695);
     chackBalance();

  }
}
