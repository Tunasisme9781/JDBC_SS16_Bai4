import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManagement {
    private final List<Event> events = new ArrayList<>();

    public void addEvent(Scanner sc) {
        try {
            String name = Validate.inputName(sc, "Nhập tên sự kiện: ");
            LocalDateTime startDate = Validate.inputDateTime(sc, "Nhập thời gian bắt đầu (dd/MM/yyyy HH:mm): ");
            LocalDateTime endDate = Validate.inputDateTime(sc, "Nhập thời gian kết thúc (dd/MM/yyyy HH:mm): ");
            Validate.checkEndAfterStart(startDate, endDate);

            events.add(new Event(name, startDate, endDate));
            System.out.println("Thêm sự kiện thành công!");
        } catch (InvalidInputException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    public void showAllEvents() {
        if (events.isEmpty()) {
            System.out.println("Danh sách sự kiện trống!");
            return;
        }
        System.out.println("--- DANH SÁCH SỰ KIỆN ---");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }
    }

    public void checkEventStatus(Scanner sc) {
        if (events.isEmpty()) {
            System.out.println("Danh sách sự kiện trống!");
            return;
        }

        showAllEvents();
        System.out.print("Nhập số thứ tự sự kiện cần kiểm tra: ");
        String input = sc.nextLine().trim();
        try {
            int index = Integer.parseInt(input) - 1;
            if (index < 0 || index >= events.size()) {
                System.out.println("Lỗi: Số thứ tự không hợp lệ!");
                return;
            }

            Event event = events.get(index);
            LocalDateTime now = LocalDateTime.now();
            System.out.println("Thời gian hiện tại: " + now.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            System.out.println("Sự kiện: " + event.getName());
            System.out.println("Trạng thái: " + event.getStatus());
        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
        }
    }
}
