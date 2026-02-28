package payment;

public class BikePay implements Payment {

    private static final double RATE = 0.2;

    @Override
    public double pay(long durationMillis) {
        return durationMillis * RATE;
    }
}
