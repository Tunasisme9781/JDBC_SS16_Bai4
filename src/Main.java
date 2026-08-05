import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 1200));
        products.add(new Product("Mouse", 30));
        products.add(new Product("Keyboard", 80));

        ProductProcessor processor = new ProductProcessorImpl();

        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Có sản phẩm đắt tiền");
        } else {
            System.out.println("Không có sản phẩm đắt tiền");
        }

        System.out.println("Tổng giá trị = "
                + processor.calculateTotalValue(products));

        ProductProcessor.printProductList(products);
    }
}