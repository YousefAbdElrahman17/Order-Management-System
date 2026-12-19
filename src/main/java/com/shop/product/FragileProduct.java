package main.java.com.shop.product;

public class FragileProduct extends Product{

    private double packagingFee;

    public FragileProduct(String id, String name, double basePrice, double packagingFee){
        super(id, name, basePrice);
        if(packagingFee<=0){
            throw new IllegalArgumentException("Fee must be greater or equal 0.");
        }
        this.packagingFee=packagingFee;
    }

    public double calculateItemTotal(int quantity){
        return helpCalculateItem(quantity, packagingFee);
    }

    public String getPriceNote(){
        return "+ "+packagingFee+" packing fee per unit.";
    }


}
