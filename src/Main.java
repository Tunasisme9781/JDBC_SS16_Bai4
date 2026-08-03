public class Main {
    public static void main(String[] args) {

        PaymentGateway gateway = new PaymentGateway();

        double balance = 1000;
        double amount = 1500;

        try {
            balance = gateway.processPayment(balance, amount);
            System.out.println("Thanh toán thành công.");
            System.out.println("Số dư còn lại: " + balance);

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Ghi log giao dịch.");
        }
    }
}