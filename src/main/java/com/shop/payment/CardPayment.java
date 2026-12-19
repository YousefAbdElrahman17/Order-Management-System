package main.java.com.shop.payment;

public class CardPayment implements PaymentMethod{

    private String cardHolderName;
    private String cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit){
        if(cardHolderName == null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("holder name must not be null");
        }
        if(cardNumber==null || cardNumber.length()!=16){
            throw new IllegalArgumentException("Card number length is 16");
        }
        for(int i=0; i<cardNumber.length(); i++){
            if(!Character.isDigit(cardNumber.charAt(i))){
                throw new IllegalArgumentException("Card number length is 16 digits");
            }
        }
        if(!Double.isFinite(availableLimit) || availableLimit<=0){
            throw new IllegalArgumentException("Available limit can't be null.");
        }
        this.cardHolderName = cardHolderName;
        this.cardNumber=cardNumber;
        this.availableLimit=availableLimit;
    }

    public String getPaymentName(){
//        long digits = Long.parseLong(cardNumber)/10000;
        return "Card ending "+ cardNumber.substring(12);
    }
    public double calculatePaymentFee(double orderTotal){
        return (orderTotal*2/100);
    }
    public boolean payPayment(double amount){
        if(amount<0 || !Double.isFinite(amount)) {
            return false;
        }
        if(amount<=availableLimit){
            availableLimit-=amount;
            return true;
        }
        return false;
    }
}
