public class OrderMath {

    public int calculateAveragePrice(int totalPrice, int itemCount) {
        try {
            return totalPrice / itemCount;
        } catch (ArithmeticException e) {
            System.out.println("Lỗi: Số lượng sản phẩm bằng 0, không thể tính trung bình.");
            return 0;
        }
    }

    public void displayProducts(String[] products) {
        try {
            for (String product : products) {
                System.out.println(product);
            }
        } catch (NullPointerException e) {
            System.out.println("Lỗi: Danh sách sản phẩm đang là null.");
        }
    }
}