public class PdfExportDecorator extends ReportDecorator {
    public PdfExportDecorator(IReport report) { super(report); }
    @Override public String generate() {
        System.out.println("[PDF] Генерация report.pdf");
        return wrapped.generate() + "\nPDF EXPORT: report.pdf";
    }
}