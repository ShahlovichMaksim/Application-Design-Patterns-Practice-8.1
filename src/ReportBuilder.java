import java.time.LocalDate;
public class ReportBuilder {
    private IReport report;
    public ReportBuilder(IReport base) { this.report = base; }

    public ReportBuilder filterByDate(LocalDate from, LocalDate to) {
        report = new DateFilterDecorator(report, from, to); return this;
    }
    public ReportBuilder filterByAmount(double min) {
        report = new AmountFilterDecorator(report, min); return this;
    }
    public ReportBuilder sortBy(SortingDecorator.SortBy by) {
        report = new SortingDecorator(report, by); return this;
    }
    public ReportBuilder exportCsv() {
        report = new CsvExportDecorator(report); return this;
    }
    public ReportBuilder exportPdf() {
        report = new PdfExportDecorator(report); return this;
    }
    public IReport build() { return report; }
}