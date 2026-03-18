import java.util.*;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class DateFilterDecorator extends ReportDecorator {
    private final LocalDate from, to;

    public DateFilterDecorator(IReport report, LocalDate from, LocalDate to) {
        super(report); this.from = from; this.to = to;
    }
    @Override public String generate() {
        if (wrapped instanceof SalesReport sr) {
            List<SaleRecord> filtered = sr.getData().stream()
                    .filter(r -> !r.date.isBefore(from) && !r.date.isAfter(to))
                    .collect(Collectors.toList());
            return new SalesReport(filtered).generate()
                    + "\n[Фильтр по датам: " + from + " — " + to + "]";
        }
        return wrapped.generate() + "\n[Фильтр по датам применён]";
    }
}
