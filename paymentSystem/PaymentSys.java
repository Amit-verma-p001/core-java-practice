package paymentSystem;

public interface PaymentSys {
    void pay( double ammount);

    void refund(double amount);
}

// U P I 
 class UPI implements PaymentSys{
     double balance;
     double upiId;
     UPI(double balance , double upiId){

        this.balance =balance;
        this.upiId =upiId;

     }
    @Override
    public void pay(double ammount) {
        
         if (balance<=0) {
            System.out.println("amount balance is low you can't do payment yet !");
         }
         
         if (ammount>balance) {
            System.out.println("Unvalid ammount");
         }
          else if (ammount<0) {
            System.out.println("you can't do this ");
         }
         else{
             balance-=ammount;
             System.out.println("Payment is Sussfully :");
             System.out.println("Payment of :"+ammount);
             System.out.println("YOur current balance is : "+balance);
         }
        
    }

    @Override
    public void refund(double amount) {
        balance +=amount;
        System.out.println("your refund  amount is :"+ amount);
        System.out.println("your are current balancre :"+balance);
    }

}
// Card 
class Card implements PaymentSys{
    double balance;
    double cardNumber;
    Card(double balance , double cardNumber ){
        this.balance = balance;
        this.cardNumber = cardNumber;
    }
    @Override
    public void pay(double ammount) {
 if (balance < 0) {
            System.out.println("amount balance is low you can't do payment yet !");
         }
       
         if (ammount>balance) {
            System.out.println("Unvalid ammount");
         } 
         else if (ammount<0) {
            System.out.println("you can't do this ");
         }
         else{
             balance-=ammount;
             System.out.println("Payment is Sussfully :");
             System.out.println("Payment of :"+ammount);
             System.out.println("YOur current balance is : "+balance);
         }
    }

    @Override
    public void refund(double amount) {
  balance +=amount;
        System.out.println("your refund  amount is :"+ amount);
        System.out.println("your are current balancre :"+balance);
    }
    
}
