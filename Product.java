import java.util.Scanner;

public class Product {

    // Product variables
    int pid;
    double price;
    int quantity;

    // Constructor
    Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate total amount
    static double calculateTotal(Product[] products) {

        double total = 0;

        for (int i = 0; i < products.length; i++) {
            total = total + (products[i].price * products[i].quantity);
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product[] products = new Product[5];

        // Accept 5 products
        for (int i = 0; i < 5; i++) {

            System.out.println("Enter details of Product " + (i + 1));

            System.out.print("Enter PID: ");
            int pid = sc.nextInt();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            products[i] = new Product(pid, price, quantity);

            System.out.println();
        }

        // Calculate total
        double total = calculateTotal(products);

        System.out.println("Total Amount = " + total);

        sc.close();
    }
}