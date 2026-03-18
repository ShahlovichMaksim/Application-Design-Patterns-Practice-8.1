public abstract class ReportDecorator implements IReport {
    protected final IReport wrapped;
    public ReportDecorator(IReport report) { this.wrapped = report; }
    @Override public String generate() { return wrapped.generate(); }
}