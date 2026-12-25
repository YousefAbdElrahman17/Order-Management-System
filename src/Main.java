import main.java.com.shop.control.Order;
import main.java.com.shop.control.OrderItem;
import main.java.com.shop.control.Store;
import main.java.com.shop.payment.CardPayment;
import main.java.com.shop.payment.CashOnDelivery;
import main.java.com.shop.payment.PaymentMethod;
import main.java.com.shop.payment.WalletPayment;
import main.java.com.shop.product.*;
import static main.java.com.shop.helper.HelperMethods.*;

import java.util.Scanner;

public class Main {

    static Scanner in = new Scanner(System.in);

    public static void main(){

        Store store = new Store();

        menu: while(true){
            System.out.print("""
                    ===== ShopEase order manager =====
                    1. View products
                    2. Create new order
                    3. Add product to order
                    4. Remove product from order
                    5. View order details
                    6. pay for order
                    7. Ship order
                    8. Mark order as delivered
                    9. Cancel order
                    10.View all orders
                    0.Exit
                    """);
            System.out.print("Choose an option: ");
            int choice = readInt(in);
            switch(choice){
                case 1 -> viewProducts(store);
                case 2 -> createNewOrder(store);
                case 3 -> addProductToOrder(store);
                case 4 -> removeProductFromOrder(store);
                case 5 -> viewOrderDetails(store);
                case 6 -> payForOrder(store);
                case 7 -> shipOrder(store);
                case 8 -> markOrderAsDelivered(store);
                case 9 -> cancelOrder(store);
                case 10-> viewAllOrders(store);
                case 0 -> {
                    exit();
                    break menu;
                }
                default -> chooseDefault();
            }
        }
    }


    public static void viewProducts(Store store) {
        System.out.println("--- Product Catalog ---");
        System.out.printf("%-5s %-20s %10s   %-25s%n","ID","Name","Price","Pricing");
        for(Product product: store.getCatalog()){
            System.out.printf("%-5s %-20s  %10.2f   %-40s %n",
                    product.getId(),
                    product.getName(),
                    product.getBasePrice(),
                    product.getPriceNote()
                    );
        }
    }

    public static void createNewOrder(Store store){
        System.out.print("Enter customer name: ");
        String customerName = in.nextLine();
        if(customerName==null || customerName.isBlank()){
            System.out.println("Error, invalid customer name, no order is created");
            return;
        }
        Order currentOrder = store.createOrder(customerName);
        System.out.println("Order "+currentOrder.getOrderId()+ " created for "+customerName+". Status: "+currentOrder.getStatus());
    }

    public static void addProductToOrder(Store store) {
        try {
            System.out.print("Order ID: ");
            String orderId = readNonBlankThrows(in);
            Order order = store.findOrder(orderId);
            System.out.print("Product ID: ");
            String productId = readNonBlankThrows(in);
            Product product = store.findProduct(productId);
            System.out.print("Quantity: ");
            int quantity = readIntThrows(in);
            OrderItem newItem = order.addItem(product, quantity);
            System.out.print("Added " + quantity + " x " + product.getName() + " to " + order.getOrderId() + ". Now: quantity " + newItem.getQuantity() + ", ");
            System.out.printf("%-10s %8.2f%n", "line total", newItem.getTotal());
        }catch(IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void removeProductFromOrder(Store store){
        try {
            System.out.print("Order ID: ");
            String orderId = readNonBlankThrows(in);
            Order order = store.findOrder(orderId);
            System.out.print("Product ID: ");
            String productId = readNonBlankThrows(in);
            order.removeItem(productId);
            System.out.print("Removed " +store.findProduct(productId).getId()+ " from " +order.getOrderId()+ ". ");
            System.out.printf("%-10s %8.2f%n", "New total:",order.calculateTotal());
        }catch(IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void viewOrderDetails(Store store){
        try{
            System.out.print("Order ID: ");
            String orderId = readNonBlankThrows(in);
            Order order = store.findOrder(orderId);
            int count =1;
            System.out.println("------------------------------------------");
            System.out.println("Order: "+order.getOrderId()+"              Customer: "+order.getCustomerName());
            System.out.println("Status: "+order.getStatus()+" ("+order.getStatus().getLabel()+")");
            if(order.getItems().isEmpty()){
                System.out.println("(no items yet)");
                System.out.printf("%-5s %4.2f%n","Total:",order.calculateTotal());
                return;
            }
            System.out.println("------------------------------------------");
            System.out.printf("%-2s %-20s %-3s %-10s%n","#","Product","Qty","Line Total");
            for(OrderItem item : order.getItems()){
                System.out.printf("%2d %-20s %3d %6.2f%n",count,item.getProduct().getName(),item.getQuantity(),item.getTotal());
                count++;
            }
            System.out.println("------------------------------------------");
            System.out.printf("Order total: %.2f%n", order.calculateTotal());
            if (!order.getPaymentMethodName().isEmpty()) {
                System.out.printf("Paid with: %s%n", order.getPaymentMethodName());
                System.out.printf("Fee: %.2f | Amount charged: %.2f%n",
                        order.getPaymentFee(), order.getAmountPaid());
            }
        }catch(IllegalStateException | IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void payForOrder(Store store){
        try{
            System.out.print("Order ID: ");
            String orderId = readNonBlankThrows(in);
            Order order = store.findOrder(orderId);
            System.out.printf("%-12s %6.2f%n","Order total:",order.calculateTotal());
            if(order.getItems().isEmpty()){
                System.out.println("Cannot pay for an empty order.");
                return;
            }
            System.out.print("Payment method: 1. Cash on Delivery  2. Card  3. Wallet\nChoose method: ");
            int choice = readIntThrows(in);
            PaymentMethod method = null;

            switch(choice){
                case 1 -> {
                    method = new CashOnDelivery();
                }
                case 2 -> {
                    System.out.print("Card holder name: ");
                    String name = in.nextLine();
                    System.out.print("Card number: ");
                    String cardNumber = in.nextLine();
                    System.out.print("Available limit: ");
                    double availableLimit = readDoubleThrows(in);
                    method = new CardPayment(name,cardNumber,availableLimit);

                }
                case 3 -> {
                    System.out.print("Phone number: ");
                    String phoneNumber = in.nextLine();
                    System.out.print("Balance: ");
                    double balance = readDoubleThrows(in);
                    method = new WalletPayment(phoneNumber,balance);
                }
                default -> {
                    chooseDefault();
                    return;
                }
            }
            if(!order.pay(method)){
                System.out.println("Payment declined by "+method.getName()+". "+"Order "+order.getOrderId()+" is still PENDING.");
                return;
            }

            System.out.println("Payment successful with "+method.getName()+".");
            System.out.printf("%-12s %6.2f %-5s %4.2f %-15s %6.2f%n","Order total:",order.calculateTotal(),"| Fee:",order.getPaymentFee(),"| Amount charged:",(order.calculateTotal()+order.getPaymentFee()));
            System.out.println("Order "+order.getOrderId()+" is now "+order.getStatus()+".");

        }catch(IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void shipOrder(Store store){
        try {
            System.out.print("Order ID: ");
            String orderId = readNonBlankThrows(in);
            Order order = store.findOrder(orderId);
            order.ship();
            System.out.println("Order "+order.getOrderId()+" is now SHIPPED.");
        }
        catch(IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void markOrderAsDelivered(Store store){
        try {
            System.out.print("Order ID: ");
            String orderId = in.nextLine();
            Order order = store.findOrder(orderId);
            order.deliver();
            System.out.println("Order " + order.getOrderId() + " is now DELIVERED.");
        }catch(IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void cancelOrder(Store store){
        try {
            System.out.print("Order ID: ");
            String orderId = in.nextLine();
            Order order = store.findOrder(orderId);
            double refund = order.cancel();
            System.out.println("Order " + order.getOrderId() + " is now CANCELLED.");
            if(refund!=0.00) {
                System.out.printf("%-6s %6.2f %-15s %4.2f %-15s%n", "Refund:", refund, "(the payment fee of", order.getPaymentFee(), "is not refunded)");
            }
            }catch(IllegalArgumentException | IllegalStateException e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void viewAllOrders(Store store) {
        System.out.println("--- All Orders ---");
        System.out.printf("%-10s %-20s %-5s   %-8s %-10s%n","Order ID","Customer","Lines","Total","Status");
        for (Order order : store.getAllOrders()) {
            System.out.printf("%-10s %-20s %-5d %6.2f     %-10s%n",
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getItems().size(),
                    order.calculateTotal(),
                    order.getStatus()
                    );
        }
    }

    public static void exit(){
        System.out.println("Goodbye!");
    }
    public static void chooseDefault(){
        System.out.println("Invalid option. Please choose a number from the menu.");
    }

}