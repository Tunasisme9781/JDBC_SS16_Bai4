import java.util.HashMap;
import java.util.Scanner;

public class ProductManagement {
    private final HashMap<Integer, Product> products = new HashMap<>();

    public void addProduct(Scanner sc) {
        try {
            int id = Validate.inputInt(sc, "Nhập Id: ");
            Validate.checkIdNotExists(products, id);

            String name = Validate.inputName(sc, "Nhập tên sản phẩm: ");
            double price = Validate.inputPrice(sc, "Nhập giá sản phẩm: ");

            Product product = new Product(id, name, price);
            products.put(id, product);
            System.out.println("Thêm sản phẩm thành công!");
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void updateProduct(Scanner sc) {
        try {
            int id = Validate.inputInt(sc, "Nhập Id cần sửa: ");
            Validate.checkIdExists(products, id);

            String name = Validate.inputName(sc, "Nhập tên mới: ");
            double price = Validate.inputPrice(sc, "Nhập giá mới: ");

            Product product = products.get(id);
            product.setName(name);
            product.setPrice(price);
            System.out.println("Sửa sản phẩm thành công!");
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void deleteProduct(Scanner sc) {
        try {
            int id = Validate.inputInt(sc, "Nhập Id cần xóa: ");
            Validate.checkIdExists(products, id);

            products.remove(id);
            System.out.println("Xóa sản phẩm thành công!");
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống!");
            return;
        }
        System.out.println("--- DANH SÁCH SẢN PHẨM ---");
        products.values().forEach(System.out::println);
    }

    public void filterProductsByPrice() {
        System.out.println("--- SẢN PHẨM CÓ GIÁ > 100 ---");
        products.values().stream()
                .filter(p -> p.getPrice() > 100)
                .forEach(System.out::println);

        long count = products.values().stream()
                .filter(p -> p.getPrice() > 100)
                .count();
        if (count == 0) {
            System.out.println("Không có sản phẩm nào có giá > 100!");
        }
    }

    public void calculateTotalPrice() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống! Tổng giá = 0");
            return;
        }
        double total = products.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.printf("Tổng giá trị tất cả sản phẩm: %.2f%n", total);
    }
}
