import java.util.ArrayList;
import java.util.Scanner;

class OrderItem {
    String name;
    int quantity;
    double price;

    public OrderItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

public class StoneFireEats {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<OrderItem> orderList = new ArrayList<>();

        double subtotal = 0;
        int totalItems = 0;
        boolean freeShake = false;

        while (true) {
            System.out.println("\nWelcome to StoneFire Eats!");
            System.out.println("-----------------------------");
            System.out.println("1. Burger      M70");
            System.out.println("2. Ribs        M120");
            System.out.println("3. Shake       M35");
            System.out.println("4. Exit");
            System.out.print("Enter your choice : ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                continue;
            }

            if (choice == 4) {
                break;
            }

            String itemName = "";
            double itemPrice = 0;

            switch (choice) {
                case 1:
                    itemName = "Burger";
                    itemPrice = 70;
                    break;
                case 2:
                    itemName = "Ribs";
                    itemPrice = 120;
                    break;
                case 3:
                    itemName = "Shake";
                    itemPrice = 35;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    continue;
            }

            System.out.print("How many " + itemName + "(s) would you like? ");
            int quantity;

            try {
                quantity = Integer.parseInt(scanner.nextLine());
                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than 0.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid quantity. Please enter a valid number.");
                continue;
            }

            orderList.add(new OrderItem(itemName, quantity, itemPrice));
            subtotal += quantity * itemPrice;
            totalItems += quantity;
        }


        double discount = 0;
        if (totalItems > 5) {
            discount = subtotal * 0.10;
        }

        if (subtotal > 300) {
            freeShake = true;
        }

        double finalTotal = subtotal - discount;

        System.out.println("\n------ StoneFire Eats Receipt ------");
        for (OrderItem item : orderList) {
            System.out.printf("%s x%d - M%.2f\n", item.name, item.quantity, item.price * item.quantity);
        }

        if (freeShake) {
            System.out.println("Shake x1 (Free) - M0.00");
        }

        System.out.printf("\nSubtotal: M%.2f\n", subtotal);
        if (discount > 0) {
            System.out.printf("Discount: -M%.2f\n", discount);
        }
        System.out.printf("Total: M%.2f\n", finalTotal);
        System.out.println("\nThank you for dining with StoneFire Eats!");

        scanner.close();
    }
}