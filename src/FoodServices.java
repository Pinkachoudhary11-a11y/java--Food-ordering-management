import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class FoodServices {
    private List<FoodItem> menuList = new ArrayList<>();
    private List<Order> orderList = new ArrayList<>();
    private List<Delivery> deliveryList = new ArrayList<>();
    private int orderCounter = 1;
    private int billCounter = 1001;
    private int deliveryCounter = 5001;
    public FoodServices() {
        menuList.add(new FoodItem(101, "Paneer Tikka", 220.0));
        menuList.add(new FoodItem(102, "Veg Biryani", 180.0));
        menuList.add(new FoodItem(103, "Masala Dosa", 90.0));
        menuList.add(new FoodItem(104, "Pasta", 180.0));
        menuList.add(new FoodItem(105, "Pizza", 250.0));
    }
    public void addRecipe(int id, String name, double price) {
        for (FoodItem existing : menuList) {
            if (existing.getId() == id) {
                System.out.println("Error: Recipe ID " + id + " already exists! Please use a unique ID.");
                return;
            }
        }
        FoodItem item = new FoodItem(id, name, price);
        menuList.add(item);
        System.out.println("Recipe added successfully: " + item);
    }
    public FoodItem findRecipeByName(String name) {
        for (FoodItem item : menuList) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null; 
    }
    public boolean removeRecipe(int id) {
        Iterator<FoodItem> iterator = menuList.iterator();
        while (iterator.hasNext()) {
            FoodItem item = iterator.next();
            if (item.getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
    public void displayMenu() {
        if (menuList.isEmpty()) {
            System.out.println("Menu is currently empty.");
            return;
        }
        System.out.println("\n--- Available Menu ---");
        for (FoodItem item : menuList) {
            System.out.println(item);
        }
    }
    public void placeOrder(String dishName, int quantity) {
        FoodItem foundItem = findRecipeByName(dishName);
        if (foundItem == null) {
            System.out.println("Dish '" + dishName + "' not found on the menu!");
            return;
        }
        Order newOrder = new Order(orderCounter++, foundItem.getName(), quantity, foundItem.getPrice());
        orderList.add(newOrder);
        System.out.println("Order placed! " + newOrder);
    }
    public Bill generateBill(String customerName) {
        if (orderList.isEmpty()) {
            return null;
        }
        double subtotal = 0.0;
        for (Order order : orderList) {
            subtotal += order.getTotalAmount();
        }
        double gst = subtotal * 0.05;
        double finalAmount = subtotal + gst;

        return new Bill(billCounter++, customerName, new ArrayList<>(orderList), subtotal, gst, finalAmount);
    }
    public Delivery assignDelivery(int billId, String address, String partnerName) {
        Delivery delivery = new Delivery(deliveryCounter++, billId, address, partnerName, "Out for Delivery");
        deliveryList.add(delivery);
        return delivery;
    }
    public boolean updateDeliveryStatus(int deliveryId, String newStatus) {
        for (Delivery d : deliveryList) {
            if (d.getDeliveryId() == deliveryId) {
                d.setDeliveryStatus(newStatus);
                return true;
            }
        }
        return false;
    }
    public void displayDeliveries() {
        if (deliveryList.isEmpty()) {
            System.out.println("No deliveries assigned yet.");
            return;
        }
        for (Delivery d : deliveryList) {
            System.out.println(d);
        }
    }
}