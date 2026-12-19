package main.java.com.shop.product;

import static main.java.com.shop.helper.HelperMethods.*;

public abstract class Product {

    private final String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice){
        if(id==null || id.isBlank()){
            throw new IllegalArgumentException("Id can't be null.");
        }
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Name can't be null.");
        }
        if(basePrice<=0){
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        this.id = id;
        this.name=name;
        this.basePrice=basePrice;
    }

    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getBasePrice(){
        return basePrice;
    }

    public abstract double calculateItemTotal(int quantity);
    public abstract String getPriceNote();

    protected double helpCalculateItem(int quantity, double fee){
        if(quantity<1){
            throw new IllegalArgumentException("Quantity can't be less than 1");
        }
        return (basePrice+fee)*quantity;
    }


}
