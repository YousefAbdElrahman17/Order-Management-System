package main.java.com.shop.control;

import main.java.com.shop.enums.OrderStatus;
import main.java.com.shop.payment.PaymentMethod;
import main.java.com.shop.product.Product;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private final String orderId;
    private String customerName;
    private List<OrderItem> items= new ArrayList<>();
    private OrderStatus status=OrderStatus.PENDING;
    private String paymentMethodName="";
    private double paymentFee=0;
    private double amountPaid=0;

    public Order(String orderId, String customerName){
        if(customerName==null || customerName.isBlank()){
            throw new IllegalArgumentException("Invalid name.");
        }
        if(orderId==null || orderId.isBlank()){
            throw new IllegalArgumentException("Invalid Id.");
        }
        this.orderId=orderId;
        this.customerName=customerName.trim();
    }

    public String getOrderId() {
        return orderId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }
    public OrderStatus getStatus() {
        return status;
    }
    public String getPaymentMethodName() {
        return paymentMethodName;
    }
    public double getPaymentFee() {
        return paymentFee;
    }
    public double getAmountPaid() {
        return amountPaid;
    }

    public OrderItem addItem(Product product, int quantity){
        if(status!=OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING, Current status: "+status);
        }
        if(product==null){
            throw new IllegalArgumentException("Product can't be null");
        }
        for(int i=0; i<items.size(); i++){
            if(items.get(i).getProduct().getId().equalsIgnoreCase(product.getId()) ) {
                items.get(i).increaseQuantity(quantity);
                return items.get(i);
            }
        }
        items.add(new OrderItem(product,quantity));
        return items.getLast();
    }

    public void removeItem(String productId){
        if(status!=OrderStatus.PENDING){
            throw new IllegalStateException("Items can only be changed while the order is PENDING, Current status: "+status);
        }
        if(productId==null){
            throw new IllegalArgumentException("Product ID can't be null");
        }
        for(int i=0; i<items.size(); i++){
            if(items.get(i).getProduct().getId().equalsIgnoreCase(productId.trim()) ) {
                items.remove(i);
                return;
            }
        }
        throw new IllegalArgumentException("Product"+productId+ " is not in order "+ orderId);
    }

    public double calculateTotal(){
        double sum =0.00;
        for(int i=0; i<items.size(); i++){
            sum += items.get(i).getTotal();
        }
        return sum;
    }

    public boolean pay(PaymentMethod method){
        if(method == null){
            throw new IllegalArgumentException("Method can't be null");
        }
        if(!status.canMoveTo(OrderStatus.PAID)){
            throw new IllegalStateException("Cannot move order "+ orderId +" from "+ status+" to PAID");
        }
        if(items.isEmpty()){
            throw new IllegalStateException("Cannot pay for an empty order.");
        }
        double total = calculateTotal();
        double fee = method.calculateFee(total);
        double amount = fee + total;
        String methodName = method.getName();
        if(method.pay(amount)){
            paymentMethodName= methodName;
            status = OrderStatus.PAID;
            paymentFee=fee;
            amountPaid = amount;
            return true;
        }
        else{
            return false;
        }
    }

    public void ship(){
        if(status.canMoveTo(OrderStatus.SHIPPED)){
            status = OrderStatus.SHIPPED;
            return;
        }
        throw new IllegalStateException("Cannot move order "+ orderId +" from "+ status +" to SHIPPED, order not PAID.");
    }

    public void deliver(){
        if(status.canMoveTo(OrderStatus.DELIVERED)){
            status = OrderStatus.DELIVERED;
            return;
        }
        throw new IllegalStateException("Cannot move order "+ orderId +" from "+ status +" to DELIVERED, Order not SHIPPED.");
    }

    public double cancel(){
        if(status.canMoveTo(OrderStatus.CANCELLED)){
            double refund = calculateTotal();
            if(status == OrderStatus.PENDING) {
                status = OrderStatus.CANCELLED;
                return 0.00;
            }
            else{
                status = OrderStatus.CANCELLED;
                return refund;
            }
        }
        throw new IllegalStateException("Cannot move order"+ orderId +" from "+ status +" to CANCELLED.");
    }
}
