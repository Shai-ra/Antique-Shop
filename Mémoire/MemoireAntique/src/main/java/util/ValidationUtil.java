package util;

public final class ValidationUtil {
    private ValidationUtil() {
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidName(String value) {
        return value != null && value.trim().matches("^[A-Za-zÃ€-Ã–Ã˜-Ã¶Ã¸-Ã¿ .'-]{2,100}$");
    }

    public static boolean isValidEmail(String value) {
        return value != null && value.trim().toLowerCase().matches("^[\\w.+-]+@[\\w.-]+\\.[a-z]{2,}$");
    }

    public static boolean isValidPhone(String value) {
        return value != null && value.matches("^[0-9]{10}$");
    }

    public static boolean isValidPassword(String value) {
        return value != null && value.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%!]).{8,}$");
    }

    public static boolean isPositiveDouble(String value) {
        try {
            return Double.parseDouble(value) > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isNonNegativeInt(String value) {
        try {
            return Integer.parseInt(value) >= 0;
        } catch (Exception e) {
            return false;
        }
    }

    public static int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }

    public static Integer parseInteger(String value) {
        try {
            if (!isNotEmpty(value)) {
                return null;
            }
            return Integer.valueOf(value);
        } catch (Exception e) {
            return null;
        }
    }

    public static double parseDouble(String value, double defaultValue) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
