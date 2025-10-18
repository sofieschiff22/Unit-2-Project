public class Cake extends BakeryItem {
    // Unique instance variables
    private String size;
    private boolean hasFrosting;

    // No-argument constructor
    public Cake() {
        super();
        this.size = "Unknown";
        this.hasFrosting = false;
    }

    // Parameterized constructor
    public Cake(String name, double price, int quantity, String size, boolean hasFrosting) {
        super(name, price, quantity);
        this.size = size;
        this.hasFrosting = hasFrosting;
    }

    // Accessors and Mutators
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean getHasFrosting() {
        return hasFrosting;
    }

    public void setHasFrosting(boolean hasFrosting) {
        this.hasFrosting = hasFrosting;
    }

    // toString() method
    @Override
    public String toString() {
        return super.toString() +
               ", Size: " + size +
               ", Frosting: " + (hasFrosting ? "Yes" : "No");
    }
}
