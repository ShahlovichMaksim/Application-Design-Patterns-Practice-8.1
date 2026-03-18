public class CsvExportDecorator extends ReportDecorator {
    public CsvExportDecorator(IReport report) { super(report); }
    @Override public String generate() {
        System.out.println("[CSV] Сохранение в report.csv");
        return wrapped.generate() + "\nCSV EXPORT: report.csv ";
    }
}