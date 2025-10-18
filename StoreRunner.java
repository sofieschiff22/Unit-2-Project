public class StoreRunner {
    public static void main(String[] args) {
        System.out.println("Welcome to Sofies Bakery!");

        // Create bakery items using different constructors
        Cookie cookie1 = new Cookie("Chocolate Chip Cookie", 1.50, 24, "Chocolate Chip");
        Cookie cookie2 = new Cookie("Sugar Cookie", 1.25, 18, "Vanilla");
        Cake cake1 = new Cake("Birthday Cake", 25.00, 2, "Large", true);
        Cake cake2 = new Cake("Pound Cake", 15.00, 3, "Medium", false);

        // Display all bakery items
        System.out.println(cookie1);
        System.out.println(cookie2);
        System.out.println(cake1);
        System.out.println(cake2);

        // Demonstrate mutator methods
        System.out.println("Updating inventory...");
        cookie1.setQuantity(30);
        cake2.setPrice(17.00);

        System.out.println("After updates:");
        System.out.println(cookie1);
        System.out.println(cake2);

        System.out.println("Thank you for visiting Sofies Bakery!");
    }
}
