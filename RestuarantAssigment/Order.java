package RestaurantOrderSystem;

public class Order {

        int id;
        String name;
        String food;
        double price;

        public Order(int id, String name, String food, double price) {
            this.id = id;
            this.name = name;
            this.food = food;
            this.price = price;
        }

        public void display() {
            System.out.println("Order ID: " + id);
            System.out.println("Customer Name: " + name);
            System.out.println("Food Name: " + food);
            System.out.println("Price: " + price);
            System.out.println("-------------------------");
        }
    }

