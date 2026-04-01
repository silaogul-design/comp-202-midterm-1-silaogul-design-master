package q2;

// File: ReportBuilder.java
public class ReportBuilder {
    private StringBuilder reportContent = new StringBuilder();
    private ReportFormatter formatter;

    public ReportBuilder(ReportFormatter formatter) {
        // TODO: Initialize the formatter
    }

    public ReportBuilder addTitle(String title) {
        // TODO: Use formatter to style the title and append to reportContent
        // Hint: Don't forget to return 'this' for chaining!
        return this;
    }

    public ReportBuilder addContent(String text) {
        // TODO: Use formatter to style the body and append to reportContent
        return this;
    }

    public ReportBuilder addFooter(String note) {
        // TODO: Use formatter to style the footer and append to reportContent
        return this;
    }

    public String build() {
        // TODO: Return the final string representation
        return reportContent.toString().trim();
    }
}
