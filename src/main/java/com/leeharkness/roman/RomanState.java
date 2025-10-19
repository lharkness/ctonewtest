package com.leeharkness.roman;

enum RomanState {
    M("M", 1000),
    CM("CM", 900),
    D("D", 500),
    CD("CD", 400),
    C("C", 100),
    XC("XC", 90),
    L("L", 50),
    XL("XL", 40),
    X("X", 10),
    IX("IX", 9),
    V("V", 5),
    IV("IV", 4),
    I("I", 1),
    DONE("", 0) {
        @Override
        int process(int remaining, StringBuilder out) {
            return remaining;
        }
    };

    private final String symbol;
    private final int threshold;

    RomanState(String symbol, int threshold) {
        this.symbol = symbol;
        this.threshold = threshold;
    }

    RomanState next() {
        int idx = this.ordinal();
        RomanState[] values = RomanState.values();
        return idx < values.length - 1 ? values[idx + 1] : this;
    }

    int process(int remaining, StringBuilder out) {
        int count = remaining / threshold;
        for (int i = 0; i < count; i++) {
            out.append(symbol);
        }
        int remainder = remaining - count * threshold;
        return next().process(remainder, out);
    }
}
