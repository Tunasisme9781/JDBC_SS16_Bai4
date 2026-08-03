public class Main {
    public static void main(String[] args) {

        OrderMath orderMath = new OrderMath();

        // Chia cho 0
        int avg = orderMath.calculateAveragePrice(1000000, 0);
        System.out.println(avg);

        // Mảng null
        String[] products = null;
        orderMath.displayProducts(products);
    }
}