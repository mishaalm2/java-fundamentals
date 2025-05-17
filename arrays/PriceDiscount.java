public class PriceDiscount {
    public static void main(String[] args) {
        double[] prices = {100.0, 200.0, 300.0};
        for (double price : prices) {
            double discountedPrice = price * 0.75;
            System.out.println(discountedPrice);
        }
    }
}
