import java.util.HashMap;
import java.util.Scanner;

public class Validate {

    public static int inputInt(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String input = sc.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Id phải là số nguyên hợp lệ!");
        }
    }

    public static double inputPrice(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String input = sc.nextLine().trim();
        try {
            double price = Double.parseDouble(input);
            if (price < 0) {
                throw new InvalidInputException("Giá sản phẩm phải >= 0!");
            }
            return price;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Giá phải là số hợp lệ!");
        }
    }

    public static String inputName(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            throw new InvalidInputException("Tên sản phẩm không được để trống!");
        }
        return name;
    }

    public static void checkIdNotExists(HashMap<Integer, Product> products, int id) throws InvalidInputException {
        if (products.containsKey(id)) {
            throw new InvalidInputException("Id " + id + " đã tồn tại! Vui lòng nhập id khác.");
        }
    }

    public static void checkIdExists(HashMap<Integer, Product> products, int id) throws InvalidInputException {
        if (!products.containsKey(id)) {
            throw new InvalidInputException("Không tìm thấy sản phẩm với id = " + id + "!");
        }
    }
}
