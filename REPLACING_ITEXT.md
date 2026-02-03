# Replacing iText7 with Apache PDFBox (Optional)

If you need to avoid AGPL licensing for commercial use, you can replace iText7 with Apache PDFBox (Apache 2.0 license).

## Why Replace iText7?

**iText7 is licensed under AGPL 3.0**, which requires:
- Your entire application must be open-source under AGPL if you use iText7
- OR you must purchase a commercial license from iText Software

**Apache PDFBox** is a free alternative with Apache 2.0 license (permissive for commercial use).

## Step-by-Step Replacement Guide

### 1. Update pom.xml

**Remove iText7:**
```xml
<!-- REMOVE THIS -->
<dependency>
    <groupId>com.itextpdf</groupId>
    <artifactId>itext7-core</artifactId>
    <version>8.0.3</version>
    <type>pom</type>
</dependency>
```

**Add Apache PDFBox:**
```xml
<!-- ADD THIS INSTEAD -->
<dependency>
    <groupId>org.apache.pdfbox</groupId>
    <artifactId>pdfbox</artifactId>
    <version>3.0.1</version>
</dependency>
```

### 2. Update PdfReportService.java

Replace the file: `src/main/java/com/finance/service/PdfReportService.java`

```java
package com.finance.service;

import com.finance.dto.MonthlyReportResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Service
@Slf4j
public class PdfReportService {

    public byte[] generateMonthlyReportPdf(MonthlyReportResponse report) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                float yPosition = 750;
                float margin = 50;
                float fontSize = 12;

                // Title
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 18);
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText("Monthly Expense Report");
                contentStream.endText();
                yPosition -= 30;

                // Report period
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), fontSize);
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, yPosition);
                YearMonth period = YearMonth.parse(report.getMonth());
                contentStream.showText("Period: " + period.format(DateTimeFormatter.ofPattern("MMMM yyyy")));
                contentStream.endText();
                yPosition -= 20;

                // Total expenses
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText("Total Expenses: $" + String.format("%.2f", report.getTotalExpenses()));
                contentStream.endText();
                yPosition -= 20;

                // Number of transactions
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText("Total Transactions: " + report.getTransactionCount());
                contentStream.endText();
                yPosition -= 30;

                // Category breakdown header
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 14);
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText("Expense Breakdown by Category");
                contentStream.endText();
                yPosition -= 25;

                // Category table
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), fontSize);
                for (Map.Entry<String, BigDecimal> entry : report.getCategoryBreakdown().entrySet()) {
                    if (yPosition < 100) {
                        // Start new page if needed
                        contentStream.close();
                        page = new PDPage(PDRectangle.A4);
                        document.addPage(page);
                        PDPageContentStream newContentStream = new PDPageContentStream(document, page);
                        yPosition = 750;
                        contentStream.close();
                        return generateMonthlyReportPdf(report); // Recursive call with new page
                    }

                    contentStream.beginText();
                    contentStream.newLineAtOffset(margin, yPosition);
                    contentStream.showText(entry.getKey() + ": $" + String.format("%.2f", entry.getValue()));
                    contentStream.endText();
                    yPosition -= 18;
                }

                // Average daily spending
                yPosition -= 20;
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), fontSize);
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, yPosition);
                contentStream.showText("Average Daily Spending: $" + 
                    String.format("%.2f", report.getAverageDailySpending()));
                contentStream.endText();
            }

            // Save to byte array
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            document.save(outputStream);
            log.info("PDF report generated successfully for period: {}", report.getMonth());
            return outputStream.toByteArray();
        } catch (IOException e) {
            log.error("Error generating PDF report", e);
            throw e;
        }
    }
}
```

### 3. Test the Changes

```bash
# Clean and rebuild
./mvnw clean install

# Run the application
./mvnw spring-boot:run

# Test PDF generation
curl -X GET http://localhost:8081/api/v1/reports/monthly/pdf?month=2026-02 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  --output report.pdf
```

### 4. Update LICENSE file

After replacing iText7, update the LICENSE file to remove the AGPL notice:

Remove the section:
```
---
IMPORTANT LICENSING NOTICE FOR iText7:
...
```

### 5. Update README.md

Remove the iText7 license warnings from README.md since you're now using a permissive license.

## Comparison: iText7 vs Apache PDFBox

| Feature | iText7 (AGPL) | Apache PDFBox (Apache 2.0) |
|---------|---------------|----------------------------|
| License | AGPL 3.0 | Apache 2.0 (Permissive) |
| Commercial use | Requires license | Free |
| Ease of use | Excellent | Good |
| Documentation | Excellent | Good |
| Features | Very rich | Rich |
| Performance | Excellent | Very good |
| Community | Large | Large |

## Other Alternatives

### OpenPDF (LGPL/MPL)
```xml
<dependency>
    <groupId>com.github.librepdf</groupId>
    <artifactId>openpdf</artifactId>
    <version>1.3.34</version>
</dependency>
```

### Flying Saucer (LGPL)
For HTML to PDF conversion:
```xml
<dependency>
    <groupId>org.xhtmlrenderer</groupId>
    <artifactId>flying-saucer-pdf</artifactId>
    <version>9.1.22</version>
</dependency>
```

## Need Help?

- Apache PDFBox Documentation: https://pdfbox.apache.org/
- Examples: https://pdfbox.apache.org/2.0/examples.html
- Stack Overflow: https://stackoverflow.com/questions/tagged/pdfbox

## Conclusion

If you're building a commercial closed-source application, replacing iText7 with Apache PDFBox is recommended to avoid AGPL licensing requirements. The code above provides a drop-in replacement that maintains the same functionality.
