package RestaurantOrderSystem;


import java.util.Scanner;


public class RestaurantOrderSystem {


        static Order[] orders = new Order[100];

        static int front = 0;
        static int rear = -1;
        static int count = 0;

        static Scanner input = new Scanner(System.in);

        public static void main(String[] args) {

            int choice;

            do {
                System.out.println("\n===== RESTAURANT ORDER SYSTEM =====");
                System.out.println("1. Add Order");
                System.out.println("2. Display All Orders");
                System.out.println("3. Display First Order");
                System.out.println("4. Display Last Order");
                System.out.println("5. Process First Order");
                System.out.println("6. Count Pending Orders");
                System.out.println("7. Display Remaining Orders");
                System.out.println("8. Search Order");
                System.out.println("9. Clear All Orders");
                System.out.println("10. Exit");

                System.out.print("Enter your choice: ");
                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:
                        addOrder();
                        break;

                    case 2:
                        displayOrders();
                        break;

                    case 3:
                        displayFirstOrder();
                        break;

                    case 4:
                        displayLastOrder();
                        break;

                    case 5:
                        processOrder();
                        break;

                    case 6:
                        System.out.println("Pending Orders: " + count);
                        break;

                    case 7:
                        displayRemainingOrders();
                        break;

                    case 8:
                        searchOrder();
                        break;

                    case 9:
                        clearOrders();
                        break;

                    case 10:
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 10);

            input.close();
        }

        // Add Order
        static void addOrder() {

            if (count == orders.length) {
                System.out.println("Queue is full!");
                return;
            }

            System.out.print("Enter Order ID: ");
            int id = input.nextInt();
            input.nextLine();

            for (int i = 0; i < count; i++) {
                int index = (front + i) % orders.length;

                if (orders[index].id == id) {
                    System.out.println("Order ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Customer Name: ");
            String name = input.nextLine();
            System.out.print("Enter Food Name: ");
            String food = input.nextLine();
            System.out.print("Enter Price: ");
            double price = input.nextDouble();

            if (price <= 0) {
                System.out.println("Price must be greater than zero!");
                return;
            }
            rear = (rear + 1) % orders.length;
            orders[rear] = new Order(id, name, food, price);
            count++;
            System.out.println("Order added successfully!");
        }
        // Display All Orders
        static void displayOrders() {
            if (count == 0) {
                System.out.println("No orders available!");
                return;
            }

            System.out.println("\n===== ALL ORDERS =====");
            for (int i = 0; i < count; i++) {
                int index = (front + i) % orders.length;
                orders[index].display();
            }
        }

        // Display First Order
        static void displayFirstOrder() {
            if (count == 0) {
                System.out.println("Queue is empty!");
                return;
            }
            System.out.println("\n===== FIRST ORDER =====");
            orders[front].display();
        }
        // Display Last Order
        static void displayLastOrder() {
            if (count == 0) {
                System.out.println("Queue is empty!");
                return;
            }
            System.out.println("\n===== LAST ORDER =====");
            orders[rear].display();
        }

        // Process First Order
        static void processOrder() {

            if (count == 0) {
                System.out.println("No orders to process!");
                return;
            }

            System.out.println("\nProcessed Order:");
            orders[front].display();
            orders[front] = null;
            front = (front + 1) % orders.length;
            count--;
            if (count == 0) {
                front = 0;
                rear = -1;
            }
            System.out.println("Order processed successfully!");
        }

        // Display Remaining Orders
        static void displayRemainingOrders() {

            if (count == 0) {
                System.out.println("No remaining orders!");
                return;
            }

            System.out.println("\n===== REMAINING ORDERS =====");

            for (int i = 0; i < count; i++) {
                int index = (front + i) % orders.length;
                orders[index].display();
            }
        }

        // Search Order
        static void searchOrder() {

            if (count == 0) {
                System.out.println("Queue is empty!");
                return;
            }

            System.out.print("Enter Order ID to search: ");
            int id = input.nextInt();

            for (int i = 0; i < count; i++) {

                int index = (front + i) % orders.length;

                if (orders[index].id == id) {
                    System.out.println("Order found!");
                    orders[index].display();
                    return;
                }
            }

            System.out.println("Order not found!");
        }

        // Clear All Orders
        static void clearOrders() {

            if (count == 0) {
                System.out.println("Queue is already empty!");
                return;
            }

            for (int i = 0; i < orders.length; i++) {
                orders[i] = null;
            }

            front = 0;
            rear = -1;
            count = 0;

            System.out.println("All orders cleared successfully!");
        }
    }

