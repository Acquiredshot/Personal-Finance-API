package com.finance.service;

import com.finance.dto.MonthlyReportResponse;
import com.finance.model.User;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

@Slf4j
@Service
public class PdfReportService {

    public byte[] generatePdfReport(User user, MonthlyReportResponse report) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Title
            Paragraph title = new Paragraph("Monthly Expense Report")
                    .setFontSize(20)
                    .setBold()
                    .setTextAlignment(TextAlignment.CENTER);
            document.add(title);

            // User and Month Info
            document.add(new Paragraph("User: " + user.getName()).setFontSize(12));
            document.add(new Paragraph("Month: " + report.getMonth().toString()).setFontSize(12));
            document.add(new Paragraph(" "));

            // Summary Section
            document.add(new Paragraph("Summary").setFontSize(16).setBold());
            
            Table summaryTable = new Table(UnitValue.createPercentArray(new float[]{1, 1}));
            summaryTable.setWidth(UnitValue.createPercentValue(100));
            
            addTableRow(summaryTable, "Total Expenses:", formatCurrency(report.getTotalExpenses()));
            addTableRow(summaryTable, "Average Daily Expense:", formatCurrency(report.getAverageDailyExpense()));
            addTableRow(summaryTable, "Total Transactions:", report.getTotalTransactions().toString());
            addTableRow(summaryTable, "Top Category:", report.getTopCategory());
            addTableRow(summaryTable, "Top Category Amount:", formatCurrency(report.getTopCategoryAmount()));
            
            document.add(summaryTable);
            document.add(new Paragraph(" "));

            // Expenses by Category
            document.add(new Paragraph("Expenses by Category").setFontSize(16).setBold());
            
            Table categoryTable = new Table(UnitValue.createPercentArray(new float[]{2, 1}));
            categoryTable.setWidth(UnitValue.createPercentValue(100));
            
            addHeaderRow(categoryTable, "Category", "Amount");
            
            for (Map.Entry<String, BigDecimal> entry : report.getExpensesByCategory().entrySet()) {
                addTableRow(categoryTable, entry.getKey(), formatCurrency(entry.getValue()));
            }
            
            document.add(categoryTable);
            document.add(new Paragraph(" "));

            // Expenses by Payment Method
            document.add(new Paragraph("Expenses by Payment Method").setFontSize(16).setBold());
            
            Table paymentTable = new Table(UnitValue.createPercentArray(new float[]{2, 1}));
            paymentTable.setWidth(UnitValue.createPercentValue(100));
            
            addHeaderRow(paymentTable, "Payment Method", "Amount");
            
            for (Map.Entry<String, BigDecimal> entry : report.getExpensesByPaymentMethod().entrySet()) {
                addTableRow(paymentTable, entry.getKey(), formatCurrency(entry.getValue()));
            }
            
            document.add(paymentTable);

            document.close();
            return baos.toByteArray();
            
        } catch (Exception e) {
            log.error("Error generating PDF report", e);
            throw new RuntimeException("Failed to generate PDF report", e);
        }
    }

    private void addHeaderRow(Table table, String... headers) {
        for (String header : headers) {
            Cell cell = new Cell()
                    .add(new Paragraph(header).setBold())
                    .setBackgroundColor(new DeviceRgb(79, 70, 229))
                    .setFontColor(ColorConstants.WHITE)
                    .setTextAlignment(TextAlignment.CENTER);
            table.addHeaderCell(cell);
        }
    }

    private void addTableRow(Table table, String label, String value) {
        table.addCell(new Cell().add(new Paragraph(label)));
        table.addCell(new Cell().add(new Paragraph(value)).setTextAlignment(TextAlignment.RIGHT));
    }

    private String formatCurrency(BigDecimal amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.US);
        return formatter.format(amount);
    }
}
