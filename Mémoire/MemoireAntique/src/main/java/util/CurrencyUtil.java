package util;

public final class CurrencyUtil {
    private CurrencyUtil() {
    }

    public static String format(double amount) {
        return "NPR " + String.format("%,.2f", amount);
    }

    public static double discountAmount(double subtotal, String type, double value) {
        if ("percent".equals(type)) {
            return subtotal * value / 100.0;
        }
        if ("fixed".equals(type)) {
            return Math.min(subtotal, value);
        }
        return 0.0;
    }
}
