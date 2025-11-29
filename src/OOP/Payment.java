package OOP;
public class Payment {
	 public static void main(String[] args) {
	     Payment1 payment1 = new CreditCard("1234-5678-9012-3456");
	     payment1.pay(2500.0);

	     Payment1 payment2 = new UPI("user@upi");
	     payment2.pay(1500.0);
	 }
	}
abstract class Payment1 {
 public abstract void pay(double amount);
}


class CreditCard extends Payment1 {
 private String cardNumber;

 public CreditCard(String cardNumber) {
     this.cardNumber = cardNumber;
 }

 @Override
 public void pay(double amount) {
     System.out.println("Paying ₹" + amount + " using Credit Card. Card Number: " + cardNumber);
     
 }
}

class UPI extends Payment1 {
 private String upiId;

 public UPI(String upiId) {
     this.upiId = upiId;
 }

 @Override
 public void pay(double amount) {
     System.out.println("Paying ₹" + amount + " using UPI. UPI ID: " + upiId);
     
 }
}


