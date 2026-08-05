import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChatManagement chat = new ChatManagement();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- CONSOLE CHAT APPLICATION ---");
            System.out.println("1. Gửi tin nhắn");
            System.out.println("2. Xem lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choiceInput = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số từ 0 -> 4!");
                continue;
            }

            switch (choice) {
                case 1 -> chat.sendMessage(sc);
                case 2 -> chat.showHistory();
                case 3 -> chat.filterBySender(sc);
                case 4 -> chat.filterByDate(sc);
                case 0 -> {
                    System.out.println("Tạm biệt!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Vui lòng nhập từ 0 -> 4!");
            }
        }
    }
}
