public class FoodOrderReceipt {

    private String customerName;
    private String foodName;
    private int quantity;
    private double pricePerItem;

    public FoodOrderReceipt(String customerName, String foodName, int quantity, double pricePerItem) {
        this.customerName = customerName;
        this.foodName = foodName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public double calculateTotal() {
        return quantity * pricePerItem;
    }

    public void printReceipt() {
        System.out.println("===== Food Order Receipt =====");
        System.out.println("Customer: " + customerName);
        System.out.println("Food: " + foodName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: Rp" + pricePerItem);
        System.out.println("Total: Rp" + calculateTotal());
        System.out.println("==============================");
    }

    public static void main(String[] args) {
        FoodOrderReceipt order = new FoodOrderReceipt("Ches", "Fried Rice", 2, 20000);
        double total = order.calculateTotal();
        System.out.println("Total: Rp" + total);
        order.printReceipt();
    }

}
