package q2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Total: 3 Tests
 */
public class ReportPatternTest {

    @Test
    @DisplayName("Test 1: Builder Fluent API (Method Chaining)")
    void testBuilderFluentInterface() {
        ReportFormatter mockFormatter = new PlainTextFormatter();
        ReportBuilder builder = new ReportBuilder(mockFormatter);

        // This test checks if the student returned 'this' in their Builder methods.
        // If they returned null or a new object, this will fail.
        ReportBuilder result = builder.addTitle("Title").addContent("Content").addFooter("Footer");

        assertNotNull(result, "Builder methods should not return null.");
        assertSame(builder, result, "Builder methods must return the same instance (this) to support chaining.");
    }

    @Test
    @DisplayName("Test 2: Bridge Pattern (HTML Implementation)")
    void testHtmlBridgeImplementation() {
        // This test ensures the Builder correctly delegates formatting to the Bridge (HtmlFormatter)
        ReportBuilder builder = new ReportBuilder(new HtmlFormatter());

        String result = builder.addTitle("Header")
                .addContent("Body Text")
                .build();

        // Normalize strings to ignore minor whitespace issues but enforce tag structure
        String normalizedResult = result.replace(" ", "").toLowerCase();

        assertTrue(normalizedResult.contains("<h1>header</h1>"), "HTML Header tag is missing or incorrect.");
        assertTrue(normalizedResult.contains("<p>bodytext</p>"), "HTML Body tag is missing or incorrect.");
        assertFalse(normalizedResult.contains("TITLE:"), "HTML output should not contain PlainText labels.");
    }

    @Test
    @DisplayName("Test 3: Bridge Pattern (PlainText Implementation)")
    void testPlainTextBridgeImplementation() {
        // This test ensures the same Builder logic works with a different Bridge implementation
        ReportBuilder builder = new ReportBuilder(new PlainTextFormatter());

        String result = builder.addTitle("Report")
                .addFooter("Page 1")
                .build();

        assertTrue(result.contains("TITLE: Report"), "Plain text header format is incorrect.");
        assertTrue(result.contains("FOOTER: Page 1"), "Plain text footer format is incorrect.");
        assertFalse(result.contains("<h1>"), "Plain text output should not contain HTML tags.");
    }
}
