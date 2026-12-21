package main.java.com.shop.control;

import main.java.com.shop.payment.*;
import main.java.com.shop.product.Product;

public class OrderItem {

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity){
        if(product==null){
            throw new IllegalArgumentException("Product is required, Must not be null");
        }
        if(quantity<1 || quantity>50){
            throw new IllegalArgumentException("Quantity must be between 1 and 50");
        }
        this.product=product;
        this.quantity=quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }

    public void increaseQuantity(int extra){
        if((extra+quantity)>50 || extra<1){
            throw new IllegalArgumentException("Extra must be positive, Quantity must not exceed 50.");
        }
        quantity+=extra;
    }
}
