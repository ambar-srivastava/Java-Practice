public class ShoppingCart {
    public static void main(String[] args) {
        double price = 250.0;         // price per item
        int quantity = 3;             // number of items
        double discountPercent = 10;  // 10% discount

        // subtotal = price * quantity
        double subtotal = price * quantity;

        // discount amount based on percentage
        double discountAmount = subtotal * (discountPercent / 100);

        // final total after discount
        double total = subtotal - discountAmount;

        System.out.println("Price per item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount (10%): " + discountAmount);
        System.out.println("Total after discount: " + total);
    }
}
