package utils;

public class CurrencyConverter {
   
    public static final double IOF = 0.06;

    public static double dollarToReal(double dollarPrice, double quantity) {
        return dollarPrice * quantity * (1.0 + IOF);
    }
}
