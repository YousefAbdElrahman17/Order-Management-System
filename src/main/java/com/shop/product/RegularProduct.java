package main.java.com.shop.product;

public class RegularProduct extends Product{


    public RegularProduct(String id, String name, double basePrice){
        super(id, name, basePrice);
    }

    public double calculateItemTotal(int quantity){
       return helpCalculateItem(quantity,0);
    }
    public String getPriceNote(){
        return "Standard price.";
    }

}
