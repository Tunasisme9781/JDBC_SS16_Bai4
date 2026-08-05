import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatManagement {
    private final List<Message> messages = new ArrayList<>();

    public void sendMessage(Scanner sc) {
        try {
            String sender = Validate.inputNonEmpty(sc, "Nhập tên người gửi: ");
            String content = Validate.inputNonEmpty(sc, "Nhập nội dung tin nhắn: ");

            Message message = new Message(sender, content, LocalDateTime.now());
            messages.add(message);
            System.out.println("Gửi tin nhắn thành công!");
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào!");
            return;
        }
        System.out.println("--- LỊCH SỬ CHAT ---");
        messages.forEach(System.out::println);
    }

    public void filterBySender(Scanner sc) {
        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào!");
            return;
        }

        try {
            String sender = Validate.inputNonEmpty(sc, "Nhập tên người gửi cần lọc: ");
            System.out.println("--- TIN NHẮN CỦA " + sender.toUpperCase() + " ---");

            long count = messages.stream()
                    .filter(m -> m.getSender().equalsIgnoreCase(sender))
                    .peek(System.out::println)
                    .count();

            if (count == 0) {
                System.out.println("Không tìm thấy tin nhắn nào từ người gửi này!");
            }
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void filterByDate(Scanner sc) {
        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào!");
            return;
        }

        try {
            LocalDate date = Validate.inputDate(sc, "Nhập ngày cần lọc (dd/MM/yyyy): ");
            System.out.println("--- TIN NHẮN NGÀY " + date.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " ---");

            long count = messages.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(date))
                    .peek(System.out::println)
                    .count();

            if (count == 0) {
                System.out.println("Không có tin nhắn nào trong ngày này!");
            }
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}
