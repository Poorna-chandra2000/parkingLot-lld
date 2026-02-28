package factory;

import payment.BikePay;
import payment.CarPay;
import payment.Payment;

public class PaymentFactory {

    private PaymentFactory() {}

    public static Payment getPaymentByVehicleType(String vehicleType) {
        switch (vehicleType.toLowerCase()) {
            case "car":  return new CarPay();
            case "bike": return new BikePay();
            default:     throw new IllegalArgumentException("No payment strategy for: " + vehicleType);
        }
    }

    public static Payment getPaymentByMode(String vehicleType, String paymentMode) {
        System.out.println("[PaymentFactory] Mode selected: " + paymentMode.toUpperCase());
        return getPaymentByVehicleType(vehicleType);
    }
}
