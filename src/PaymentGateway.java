public class PaymentGateway {

    public double processPayment(double balance, double amount)
            throws InsufficientFundsException {

        if (amount < 0) {
            throw new IllegalArgumentException("Số tiền thanh toán không được âm.");
        }

        if (balance < amount) {
            throw new InsufficientFundsException("Số dư không đủ.");
        }

        balance -= amount;
        return balance;
    }
}