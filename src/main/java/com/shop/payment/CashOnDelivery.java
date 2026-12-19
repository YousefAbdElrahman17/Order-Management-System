package main.java.com.shop.payment;

public class CashOnDelivery implements PaymentMethod {

    public String getPaymentName(){
        return "Cash on Delivery";
    }

    public double calculatePaymentFee(double orderTotal){
        return 25;
    }
    public boolean payPayment(double amount){
        return amount>=5000.00;
    }


}
