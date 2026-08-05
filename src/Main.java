import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EventManagement management = new EventManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- EVENT MANAGEMENT SYSTEM ---");
            System.out.println("1. Thêm sự kiện");
            System.out.println("2. Hiển thị danh sách sự kiện");
            System.out.println("3. Kiểm tra trạng thái sự kiện");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choiceInput = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số từ 0 -> 3!");
                continue;
            }

            switch (choice) {
                case 1 -> management.addEvent(sc);
                case 2 -> management.showAllEvents();
                case 3 -> management.checkEventStatus(sc);
                case 0 -> {
                    System.out.println("Tạm biệt!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Vui lòng nhập từ 0 -> 3!");
            }
        }
    }
}
