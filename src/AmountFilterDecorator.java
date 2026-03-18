import java.util.*;
import java.util.stream.Collectors;
public class AmountFilterDecorator extends ReportDecorator {
    private final double minAmount;

    public AmountFilterDecorator(IReport report, double minAmount) {
        super(report); this.minAmount = minAmount;
    }
    @Override public String generate() {
        if (wrapped instanceof SalesReport sr) {
            List<SaleRecord> filtered = sr.getData().stream()
                    .filter(r -> r.amount >= minAmount)
                    .collect(Collectors.toList());
            return new SalesReport(filtered).generate()
                    + "\n[Фильтр: сумма >= " + minAmount + "]";
        }
        if (wrapped instanceof UserReport ur) {
            List<UserRecord> filtered = ur.getData().stream()
                    .filter(r -> r.totalSpent >= minAmount)
                    .collect(Collectors.toList());
            return new UserReport(filtered).generate()
                    + "\n[Фильтр: расходы >= " + minAmount + "]";
        }
        return wrapped.generate();
    }
}