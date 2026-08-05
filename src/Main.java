import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManagement management = new ProductManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- PRODUCT MANAGEMENT SYSTEM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Hiển thị sản phẩm");
            System.out.println("5. Hiển thị sản phẩm (Giá > 100)");
            System.out.println("6. Tổng giá sản phẩm");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choiceInput = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số từ 0 -> 6!");
                continue;
            }

            switch (choice) {
                case 1 -> management.addProduct(sc);
                case 2 -> management.updateProduct(sc);
                case 3 -> management.deleteProduct(sc);
                case 4 -> management.showProducts();
                case 5 -> management.filterProductsByPrice();
                case 6 -> management.calculateTotalPrice();
                case 0 -> {
                    System.out.println("Tạm biệt!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Vui lòng nhập từ 0 -> 6!");
            }
        }
    }
}
