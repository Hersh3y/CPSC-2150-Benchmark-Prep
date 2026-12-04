package edu.example.printshop.util;

import java.util.Locale;

public final class Money {
    private Money() {
    }

    public static String format(int cents) {
        return String.format(Locale.ROOT, "$%d.%02d", cents / 100, cents % 100);
    }
}
