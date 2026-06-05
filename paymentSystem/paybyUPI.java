package paymentSystem;
import paymentSystem.UPI;
public class paybyUPI {
    public static void main(String[] args) {
        UPI uplpayment = new UPI(500, 403932);
        uplpayment.pay(49);
        uplpayment.refund(400);
    }
}
