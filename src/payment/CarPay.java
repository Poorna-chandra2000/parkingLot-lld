package payment;

public class CarPay implements Payment {

    private static final double RATE = 0.5;

    @Override
    public double pay(long durationMillis) {
        return durationMillis * RATE;
    }
}
