public class BakeryItem {
    // Shared instance variables
    private String name;
    private double price;
    private int quantity;

    // No-argument constructor
    public BakeryItem() {
        this.name = "Unknown Item";
        this.price = 0.0;
        this.quantity = 0;
    }

    // Parameterized constructor
    public BakeryItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Accessors 
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Method to calculate total cost
    public double totalCost() {
        return price * quantity;
    }

    // toString() method
    @Override
    public String toString() {
        return "Bakery Item: " + name +
               ", Price: $" + price +
               ", Quantity: " + quantity +
               ", Total: $" + String.format("%.2f", totalCost());
    }
}
