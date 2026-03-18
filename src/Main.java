import java.util.*;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {

        System.out.println("1. Простой отчёт");
        System.out.println(new SalesReport().generate());

        System.out.println("\n2. Фильтр по датам + сортировка + CSV");
        IReport r2 = new ReportBuilder(new SalesReport())
                .filterByDate(LocalDate.of(2025,1,1), LocalDate.of(2025,2,28))
                .sortBy(SortingDecorator.SortBy.AMOUNT)
                .exportCsv().build();
        System.out.println(r2.generate());

        System.out.println("\n3. Фильтр по сумме >= 30000 + PDF");
        IReport r3 = new ReportBuilder(new SalesReport())
                .filterByAmount(30000).exportPdf().build();
        System.out.println(r3.generate());

        System.out.println("\n4. Пользователи: сортировка + CSV");
        IReport r4 = new ReportBuilder(new UserReport())
                .sortBy(SortingDecorator.SortBy.AMOUNT)
                .exportCsv().build();
        System.out.println(r4.generate());

        System.out.println("\n5. Все декораторы вместе");
        IReport r5 = new ReportBuilder(new SalesReport())
                .filterByDate(LocalDate.of(2025,1,1), LocalDate.of(2025,3,31))
                .filterByAmount(10000)
                .sortBy(SortingDecorator.SortBy.AMOUNT)
                .exportCsv().exportPdf().build();
        System.out.println(r5.generate());
    }
}