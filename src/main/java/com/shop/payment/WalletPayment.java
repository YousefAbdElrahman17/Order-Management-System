package main.java.com.shop.payment;

public class WalletPayment implements PaymentMethod{

    private String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance){
        if(phoneNumber==null || phoneNumber.length()!=11 || phoneNumber.charAt(0)!='0' || phoneNumber.charAt(1)!='1'){
            throw new IllegalArgumentException("Phone number must be 11 digits, starting with \"01\".");
        }
        for(int i=2; i<phoneNumber.length(); i++){
            if(!Character.isDigit(phoneNumber.charAt(i))){
                throw new IllegalArgumentException("Phone number must be 11 digits, starting with \"01\".");
            }
        }
        if(balance<0 || !Double.isFinite(balance)){
            throw new IllegalArgumentException("Balance must be 0 or more.");
        }
        this.phoneNumber=phoneNumber;
        this.balance=balance;
    }

    public String getPaymentName(){
        return "Wallet "+phoneNumber;
    }
    public double calculatePaymentFee(double orderTotal){
        return 0.00;
    }
    public boolean payPayment(double amount){
        if(amount<0 || !Double.isFinite(amount)){
            return false;
        }
        if(balance>=amount){
            balance-=amount;
            return true;
        }
        return false;
    }
}
