import java.util.*;
import java.time.LocalDate;
public class SaleRecord {
    public final String orderId, product;
    public final double amount;
    public final LocalDate date;

    public SaleRecord(String orderId, String product, double amount, LocalDate date) {
        this.orderId = orderId; this.product = product;
        this.amount = amount;  this.date = date;
    }
    @Override public String toString() {
        return orderId + " | " + product + " | " + amount + " | " + date;
    }
}