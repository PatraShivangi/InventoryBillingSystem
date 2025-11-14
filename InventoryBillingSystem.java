// INVENTORY BILLING SYSTEM  


import java.util.*;

class Item {
    String name;
    double price;
    int quantity;

    Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

public class InventoryBillingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // List to store purchased items
        ArrayList<Item> cart = new ArrayList<>();

        System.out.println("----- INVENTORY BILLING SYSTEM -----");

        while (true) {

            System.out.println("\n1. Add Item to Cart");
            System.out.println("2. Generate Bill");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // to clear buffer

            if (choice == 1) {

                // Taking item details
                System.out.print("Enter Item Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Item Price: ");
                double price = sc.nextDouble();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                // Add item to cart
                cart.add(new Item(name, price, qty));
                System.out.println("Item Added Successfully!");

            } else if (choice == 2) {

                // Generate final bill
                double total = 0;

                System.out.println("\n---------- FINAL BILL ----------");
                System.out.printf("%-15s %-10s %-10s %-10s\n", "Item", "Price", "Qty", "Total");
                System.out.println("----------------------------------------------");

                for (Item i : cart) {
                    double t = i.price * i.quantity;
                    total += t;
                    System.out.printf("%-15s %-10.2f %-10d %-10.2f\n", i.name, i.price, i.quantity, t);
                }

                System.out.println("----------------------------------------------");

                double gst = total * 0.18;     // 18% GST
                double grandTotal = total + gst;

                System.out.println("Subtotal : " + total);
                System.out.println("GST 18% : " + gst);
                System.out.println("Grand Total : " + grandTotal);
                System.out.println("----------------------------------------------");

            } else if (choice == 3) {
                System.out.println("Exiting... Thank you!");
                break;

            } else {
                System.out.println("Invalid Choice. Try Again!");
            }
        }

        sc.close();
    }
}
