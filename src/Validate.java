import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Validate {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static String inputName(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            throw new InvalidInputException("Tên sự kiện không được để trống!");
        }
        return name;
    }

    public static LocalDateTime inputDateTime(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String input = sc.nextLine().trim();
        try {
            return LocalDateTime.parse(input, FORMATTER);
        } catch (DateTimeParseException e) {
            throw new InvalidInputException("Định dạng ngày giờ không hợp lệ! Vui lòng nhập theo dd/MM/yyyy HH:mm");
        }
    }

    public static void checkEndAfterStart(LocalDateTime start, LocalDateTime end) throws InvalidInputException {
        if (!end.isAfter(start)) {
            throw new InvalidInputException("Thời gian kết thúc phải sau thời gian bắt đầu!");
        }
    }
}
