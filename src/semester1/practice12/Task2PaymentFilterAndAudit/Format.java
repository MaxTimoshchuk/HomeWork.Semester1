package semester1.practice12.Task2PaymentFilterAndAudit;

public class Format {
    public static String num(double value) {
        long cents = Math.round(value * 100);
        boolean negative = cents < 0;
        cents = Math.abs(cents);

        long whole = cents / 100;
        long fraction = cents % 100;

        String result = whole + "." + (fraction < 10 ? "0" : "") + fraction;
        return negative ? "-" + result : result;
    }
    public static String padRight(String text, int width) {
        while (text.length() < width) {
            text = text + " ";
        }
        return text;
    }
    public static String padLeft(String text, int width) {
        while (text.length() < width) {
            text = " " + text;
        }
        return text;
    }
}
