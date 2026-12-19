package main.java.com.shop.payment;

public interface PaymentMethod {

    String getPaymentName();
    double calculatePaymentFee(double orderTotal);
    boolean payPayment(double amount);

}
