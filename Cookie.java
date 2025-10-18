public class Cookie extends BakeryItem {
    // Unique instance variable
    private String flavor;

    // No-argument constructor
    public Cookie() {
        super();
        this.flavor = "Unknown";
    }

    // Parameterized constructor
    public Cookie(String name, double price, int quantity, String flavor) {
        super(name, price, quantity);
        this.flavor = flavor;
    }

    // Accessor and Mutator
    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    // toString() method
    @Override
    public String toString() {
        return super.toString() + ", Flavor: " + flavor;
    }
}
