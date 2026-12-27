package util;

public class CurrencyConverter {
    public static double dollarPrice;
    public static double dollar;

    public static double reais(){
        return (dollar * dollarPrice) + (dollar * dollarPrice * 0.06);
    }
}
