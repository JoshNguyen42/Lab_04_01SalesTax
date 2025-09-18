public class main
{
    public static void main(String[] args) {

        double purchasePrice = 100.0;
        final double SALES_TAX_RATE = 0.05; // 5% sales tax
        double salesTax = purchasePrice * SALES_TAX_RATE;
        double totalPrice = purchasePrice + salesTax;

        System.out.println("Purchase Price: $" + purchasePrice);
        System.out.println("Sales Tax (5%): $" + salesTax);
        System.out.println("Total Price: $" + totalPrice);
    }
}
