package main.java.com.shop.control;

import main.java.com.shop.product.BulkProduct;
import main.java.com.shop.product.FragileProduct;
import main.java.com.shop.product.Product;
import main.java.com.shop.product.RegularProduct;

import java.beans.FeatureDescriptor;
import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<Product> catalog=new ArrayList<>();
    private List<Order> orders=new ArrayList<>();
    private int nextOrderNumber=1001;
    private static final String ordText= "ORD-";


    public Store(){
        catalog.add(new RegularProduct("P1","Wireless Mouse", 350.00));
        catalog.add(new BulkProduct("P2","USB-C Cable", 120.00,5,10));
        catalog.add(new FragileProduct("P3", "Glass Vase",480.00,30.00));
        catalog.add(new BulkProduct("P4","Notebook A5", 45.00,10,15));
        catalog.add(new RegularProduct("P5","Desk Lamp",900.00));
        catalog.add(new FragileProduct("P6","Ceramic Mug Set", 260.00,20.00));
    }

    public List<Product> getCatalog(){
        return List.copyOf(catalog);
    }

    public Product findProduct(String productId){
        if(productId == null || productId.isBlank()){
            throw new IllegalArgumentException("Product ID can't be empty or null");
        }
        for(int i=0; i<catalog.size(); i++){
            if(catalog.get(i).getId().equalsIgnoreCase(productId.trim())){
                return catalog.get(i);
            }
        }
        throw new IllegalArgumentException("Product not found: "+productId);
    }

    public Order createOrder(String customerName){
        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("Invalid customer name.");
        }
        orders.add(new Order((ordText+nextOrderNumber),customerName));
        nextOrderNumber++;
        return orders.getLast();
    }

    public Order findOrder(String orderId){
        if(orderId == null || orderId.isBlank()){
            throw new IllegalArgumentException("Order ID can't be empty or null");
        }
        for(int i=0; i< orders.size(); i++){
            if(orders.get(i).getOrderId().equalsIgnoreCase(orderId.trim())){
                return orders.get(i);
            }
        }
        throw new IllegalArgumentException("Order not found: "+orderId);
    }

    public List<Order> getAllOrders(){
        return List.copyOf(orders);
    }
}
