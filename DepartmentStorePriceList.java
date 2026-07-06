import java.util.ArrayList;
import java.util.List;

// Represents a single product in the store
class Product {
    private int id;
    private String name;
    private String category;
    private double price;

    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
}

public class DepartmentStorePriceList {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        // Sample data - add/remove products as needed
        products.add(new Product(101, "Men's T-Shirt", "Apparel", 499.00));
        products.add(new Product(102, "Women's Kurti", "Apparel", 899.00));
        products.add(new Product(103, "Kids Shoes", "Footwear", 1249.50));
        products.add(new Product(104, "Non-Stick Pan", "Kitchenware", 650.00));
        products.add(new Product(105, "Bath Towel Set", "Home", 750.00));
        products.add(new Product(106, "Wrist Watch", "Accessories", 2199.99));
        products.add(new Product(107, "Backpack", "Accessories", 1350.00));
        products.add(new Product(108, "Bedsheet Set", "Home", 999.00));

        printPriceList(products);
        System.out.println();
        printTotalInventoryValue(products);
    }

    // Prints a neatly formatted price list table
    static void printPriceList(List<Product> products) {
        System.out.println("========== DEPARTMENT STORE - PRODUCT PRICE LIST ==========");
        System.out.printf("%-6s %-20s %-14s %-10s%n", "ID", "Product Name", "Category", "Price (Rs.)");
        System.out.println("-------------------------------------------------------------");

        for (Product p : products) {
            System.out.printf("%-6d %-20s %-14s %-10.2f%n",
                    p.getId(), p.getName(), p.getCategory(), p.getPrice());
        }
        System.out.println("=============================================================");
    }

    // Calculates and prints the total value of all listed products
    static void printTotalInventoryValue(List<Product> products) {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        System.out.printf("Total Inventory Value: Rs. %.2f%n", total);
    }
}
