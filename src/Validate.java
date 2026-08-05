import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Validate {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String inputNonEmpty(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String input = sc.nextLine().trim();
        if (input.isEmpty()) {
            throw new InvalidInputException("Không được để trống!");
        }
        return input;
    }

    public static LocalDate inputDate(Scanner sc, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String input = sc.nextLine().trim();
        try {
            return LocalDate.parse(input, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new InvalidInputException("Định dạng ngày không hợp lệ! Vui lòng nhập theo dd/MM/yyyy");
        }
    }
}
