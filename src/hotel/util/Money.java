package hotel.util;

import java.text.NumberFormat;
import java.util.Locale;

public class Money {
    private static final Locale CO = Locale.forLanguageTag("es-CO");
    private static final NumberFormat NF = NumberFormat.getCurrencyInstance(CO);

    public static String format(double amount) {
        synchronized (NF) {
            return NF.format(amount);
        }
    }
}