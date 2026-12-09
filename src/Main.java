import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("----- Welcome to Food Ordering System -----\n");
        Scanner sc = new Scanner(System.in);
        FoodServices foodService = new FoodServices();
        while (true) {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Add new recipe");
            System.out.println("2. Find recipe");
            System.out.println("3. Remove recipe");
            System.out.println("4. View all recipes");
            System.out.println("5. Place an order");
            System.out.println("6. Generate bill & assign delivery");
            System.out.println("7. View all deliveries");
            System.out.println("8. Update delivery status");
            System.out.println("Enter 'q' to Exit");
            System.out.print("Enter your choice below: ");
            String choice = sc.next();
            sc.nextLine(); 
            if (choice.equalsIgnoreCase("q")) {
                System.out.println("Exiting from the system. Goodbye!!!!!");
                break;
            }
            switch (choice) {
                case "1":
                    System.out.print("Enter Recipe ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Recipe Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Recipe Price: ");
                    double price = sc.nextDouble();

                    foodService.addRecipe(id, name, price);
                    break;

                case "2":
                    System.out.print("Enter Recipe Name to search: ");
                    String searchName = sc.nextLine();
                    FoodItem found = foodService.findRecipeByName(searchName);

                    if (found != null) {
                        System.out.println("Recipe Found -> " + found);
                    } else {
                        System.out.println("Recipe not found!");
                    }
                    break;

                case "3":
                    System.out.print("Enter Recipe ID to remove: ");
                    int removeId = sc.nextInt();

                    if (foodService.removeRecipe(removeId)) {
                        System.out.println("Recipe removed successfully.");
                    } else {
                        System.out.println("Recipe ID not found.");
                    }
                    break;
                case "4":
                    foodService.displayMenu();
                    break;
                case "5":
                    System.out.print("Enter Dish Name to order: ");
                    String orderName = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    foodService.placeOrder(orderName, qty);
                    break;
                case "6":
                    System.out.print("Enter Customer Name: ");
                    String custName = sc.nextLine();
                    Bill bill = foodService.generateBill(custName);
                    if (bill != null) {
                        System.out.println(bill);
                        System.out.print("Do you need home delivery? (yes/no): ");
                        String needDelivery = sc.nextLine();
                        
                        if (needDelivery.equalsIgnoreCase("yes")) {
                            System.out.print("Enter Delivery Address: ");
                            String address = sc.nextLine();
                            
                            System.out.print("Enter Delivery Partner Name: ");
                            String partner = sc.nextLine();
                            
                            Delivery delivery = foodService.assignDelivery(bill.getBillId(), address, partner);
                            System.out.println("Delivery Assigned!" + delivery);
                        }
                    } else {
                        System.out.println("No orders placed yet! Please place an order first.");
                    }
                    break;
                case "7":
                    foodService.displayDeliveries();
                    break;
                case "8":
                    System.out.print("Enter Delivery ID to update: ");
                    int delId = sc.nextInt();
                    sc.nextLine();                    
                    System.out.print("Enter New Status (e.g., Delivered): ");
                    String status = sc.nextLine();                    
                    if (foodService.updateDeliveryStatus(delId, status)) {
                        System.out.println("Delivery status updated successfully.");
                    } else {
                        System.out.println("Delivery ID not found.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please select a proper option from [1-8] or 'q'.");
                    break;
            }
        }
        sc.close();
    }
}