package com.leeharkness.roman;

public final class RomanConverter {
    private RomanConverter() {}

    public static String toRoman(int value) {
        if (value < 1 || value > 3999) {
            throw new IllegalArgumentException("Value must be in the range 1..3999");
        }
        StringBuilder sb = new StringBuilder();
        RomanState.M.process(value, sb);
        return sb.toString();
    }
}
