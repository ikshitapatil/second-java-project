import java.math.BigDecimal;

public class TaxCalculation {

    public static void main(String[] args) {

        // using double
        double netPricePatil = 9.99;
        double vatRatePatil = 0.23;

        double grossPricePatil = netPricePatil * (1 + vatRatePatil);
        System.out.println("Gross price (double): " + grossPricePatil);

        double totalGrossPatil = grossPricePatil * 10000;
        System.out.println("Total gross for 10000 items (double): " + totalGrossPatil);

        double totalNetPatil = totalGrossPatil / (1 + vatRatePatil);
        System.out.println("Net value after removing VAT (double): " + totalNetPatil);

        // using BigDecimal
        BigDecimal pricePatil = new BigDecimal("9.99");
        BigDecimal vatPatil = new BigDecimal("0.23");

        BigDecimal grossPatil = pricePatil.multiply(vatPatil.add(BigDecimal.ONE));
        System.out.println("Gross price (BigDecimal): " + grossPatil);

        BigDecimal totalGrossBDPatil = grossPatil.multiply(new BigDecimal("10000"));
        System.out.println("Total gross for 10000 items (BigDecimal): " + totalGrossBDPatil);

        BigDecimal totalNetBDPatil = totalGrossBDPatil.divide(vatPatil.add(BigDecimal.ONE));
        System.out.println("Net value after removing VAT (BigDecimal): " + totalNetBDPatil);

        System.out.println("Conclusion: BigDecimal is more precise for financial calculations.");

    }
}