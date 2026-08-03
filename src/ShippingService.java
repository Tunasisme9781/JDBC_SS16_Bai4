public class ShippingService {

    public String generateWaybill(Customer cust) {

        if (cust == null) {
            throw new IllegalArgumentException("Thiếu thông tin địa chỉ");
        }

        if (cust.getAddress() == null) {
            throw new IllegalArgumentException("Thiếu thông tin địa chỉ");
        }

        if (cust.getAddress() == null ||
                cust.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Thiếu thông tin địa chỉ");
        }

        return "Ship to: " + cust.getAddress();
    }
}