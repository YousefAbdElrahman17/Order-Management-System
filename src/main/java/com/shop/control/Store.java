package main.java.com.shop.control;

import main.java.com.shop.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private List<Product> catalog;
    private List<Order> orders=new ArrayList<>();
    private int nextOrderNumber=1001;

    public Store(){

    }

    public List<Product> getCatalog(){
        return List.copyOf(catalog);
    }

    public Product findProduct(String productId){

    }

    public Order createOrder(String customerName){

    }

    public Order findOrder(String orderId){

    }

    public List<Order> getAllOrders(){
        return List.copyOf(orders);
    }






































}
