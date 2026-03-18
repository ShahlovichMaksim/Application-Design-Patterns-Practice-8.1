import java.util.*;
import java.time.LocalDate;
import java.util.stream.Collectors;
public class SortingDecorator extends ReportDecorator {
    public enum SortBy { DATE, AMOUNT }
    private final SortBy sortBy;

    public SortingDecorator(IReport report, SortBy sortBy) {
        super(report); this.sortBy = sortBy;
    }
    @Override public String generate() {
        if (wrapped instanceof SalesReport sr) {
            Comparator<SaleRecord> cmp = sortBy == SortBy.AMOUNT
                    ? Comparator.comparingDouble(r -> -r.amount)
                    : Comparator.comparing(r -> r.date);
            List<SaleRecord> sorted = sr.getData().stream()
                    .sorted(cmp).collect(Collectors.toList());
            return new SalesReport(sorted).generate()
                    + "\n[Сортировка: по " + sortBy + "]";
        }
        if (wrapped instanceof UserReport ur) {
            List<UserRecord> sorted = ur.getData().stream()
                    .sorted(Comparator.comparingDouble(r -> -r.totalSpent))
                    .collect(Collectors.toList());
            return new UserReport(sorted).generate()
                    + "\n[Сортировка: по расходам]";
        }
        return wrapped.generate();
    }
}