package main.java.com.shop.product;

public class BulkProduct extends Product{

    private int bulkThreshold;
    private double discountPercent;

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent){
        super(id, name, basePrice);
        if(bulkThreshold<2){
            throw new IllegalArgumentException("Threshold must be at least 2.");
        }
        if(discountPercent<=0 || discountPercent>50){
            throw new IllegalArgumentException("Discount must be greater than 0 an at least 50%");
        }
        this.bulkThreshold=bulkThreshold;
        this.discountPercent=discountPercent;
    }


    public double calculateItemTotal(int quantity){
        double result = helpCalculateItem(quantity,0);
        if(quantity>=bulkThreshold){
            return (result-result*discountPercent/100);
        }
        return result;
    }
    public String getPriceNote(){
        return  discountPercent+"% off when buying "+ bulkThreshold +" or more.";
    }


}
