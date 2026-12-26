package main.java.com.shop.payment;

public class CashOnDelivery implements PaymentMethod {

    public String getName(){
        return "Cash on Delivery";
    }

    public double calculateFee(double orderTotal){
        return 25;
    }
    public boolean pay(double amount){
        return amount<=5000.00;
    }


}
