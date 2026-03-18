import java.util.*;
import java.time.LocalDate;
public class SalesReport implements IReport {
    private final List<SaleRecord> data;

    public SalesReport() {
        data = new ArrayList<>(Arrays.asList(
                new SaleRecord("ORD-001", "Ноутбук",  75000, LocalDate.of(2025,1,5)),
                new SaleRecord("ORD-002", "Телефон",  45000, LocalDate.of(2025,1,12)),
                new SaleRecord("ORD-003", "Планшет",  32000, LocalDate.of(2025,2,3)),
                new SaleRecord("ORD-004", "Наушники",  8500, LocalDate.of(2025,2,20)),
                new SaleRecord("ORD-005", "Монитор",  28000, LocalDate.of(2025,3,7))
        ));
    }
    public SalesReport(List<SaleRecord> data) { this.data = data; }
    public List<SaleRecord> getData() { return data; }

    @Override public String generate() {
        StringBuilder sb = new StringBuilder("ОТЧЁТ ПО ПРОДАЖАМ\nID | Товар | Сумма | Дата\n");
        data.forEach(r -> sb.append(r).append("\n"));
        return sb.append("Итого: ").append(data.size()).append(" строк").toString();
    }
}