package semester1.practice09.Task2WorkstationConfigurator;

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
}

