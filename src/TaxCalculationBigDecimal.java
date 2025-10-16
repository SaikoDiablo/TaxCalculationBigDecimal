import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxCalculationBigDecimal {
    public static void main(String[] args) {
        //Net price of one product
        BigDecimal netPrice = new BigDecimal("9.99");
        System.out.println("Net price of one product: " + netPrice);

        //Calculate gross price with 23% VAT
        BigDecimal vatRate = new BigDecimal("0.23");
        BigDecimal grossPrice = netPrice.multiply(BigDecimal.ONE.add(vatRate)).setScale(2, RoundingMode.HALF_UP);
        System.out.println("Gross price of one product (BigDecimal): " + grossPrice);

        //Multiply by 10,000 products
        BigDecimal totalGross = grossPrice.multiply(new BigDecimal("10000")).setScale(2, RoundingMode.HALF_UP);
        System.out.println("Total gross value for 10,000 products (BigDecimal): " + totalGross);

        //Calculate total net from total gross
        BigDecimal totalNet = totalGross.divide(BigDecimal.ONE.add(vatRate), 2, RoundingMode.HALF_UP);
        System.out.println("Total net value calculated from total gross (BigDecimal): " + totalNet);

        System.out.println("\nMy Notice: BigDecimal avoids rounding errors and gives precise financial results.");
    }
}
