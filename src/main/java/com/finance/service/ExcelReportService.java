package com.finance.service;

import com.finance.dto.MonthlyReportResponse;
import com.finance.model.Expense;
import com.finance.model.User;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ExcelReportService {

    public byte[] generateExcelReport(User user, MonthlyReportResponse report, List<Expense> expenses) {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            
            // Summary Sheet
            Sheet summarySheet = workbook.createSheet("Summary");
            createSummarySheet(summarySheet, workbook, user, report);

            // Expenses Sheet
            Sheet expensesSheet = workbook.createSheet("Expenses");
            createExpensesSheet(expensesSheet, workbook, expenses);

            // Category Analysis Sheet
            Sheet categorySheet = workbook.createSheet("Category Analysis");
            createCategorySheet(categorySheet, workbook, report);

            workbook.write(baos);
            return baos.toByteArray();

        } catch (Exception e) {
            log.error("Error generating Excel report", e);
            throw new RuntimeException("Failed to generate Excel report", e);
        }
    }

    private void createSummarySheet(Sheet sheet, Workbook workbook, User user, MonthlyReportResponse report) {
        CellStyle headerStyle = createHeaderStyle(workbook);
        CellStyle currencyStyle = createCurrencyStyle(workbook);

        int rowNum = 0;

        // Title
        Row titleRow = sheet.createRow(rowNum++);
        Cell titleCell = titleRow.createCell(0);
        titleCell.setCellValue("Monthly Expense Report");
        titleCell.setCellStyle(headerStyle);
        
        rowNum++; // Empty row

        // User info
        createRow(sheet, rowNum++, "User:", user.getName());
        createRow(sheet, rowNum++, "Month:", report.getMonth().toString());
        
        rowNum++; // Empty row

        // Summary data
        createRow(sheet, rowNum++, "Total Expenses:", report.getTotalExpenses().doubleValue(), currencyStyle);
        createRow(sheet, rowNum++, "Average Daily Expense:", report.getAverageDailyExpense().doubleValue(), currencyStyle);
        createRow(sheet, rowNum++, "Total Transactions:", report.getTotalTransactions());
        createRow(sheet, rowNum++, "Top Category:", report.getTopCategory());
        createRow(sheet, rowNum++, "Top Category Amount:", report.getTopCategoryAmount().doubleValue(), currencyStyle);

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
    }

    private void createExpensesSheet(Sheet sheet, Workbook workbook, List<Expense> expenses) {
        CellStyle headerStyle = createHeaderStyle(workbook);
        CellStyle currencyStyle = createCurrencyStyle(workbook);
        CellStyle dateStyle = createDateStyle(workbook);

        int rowNum = 0;

        // Header
        Row headerRow = sheet.createRow(rowNum++);
        String[] headers = {"Date", "Description", "Category", "Amount", "Payment Method", "Notes"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Data rows
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (Expense expense : expenses) {
            Row row = sheet.createRow(rowNum++);
            
            Cell dateCell = row.createCell(0);
            dateCell.setCellValue(expense.getDate().format(dateFormatter));
            dateCell.setCellStyle(dateStyle);
            
            row.createCell(1).setCellValue(expense.getDescription());
            row.createCell(2).setCellValue(expense.getCategory() != null ? expense.getCategory().getName() : "Uncategorized");
            
            Cell amountCell = row.createCell(3);
            amountCell.setCellValue(expense.getAmount().doubleValue());
            amountCell.setCellStyle(currencyStyle);
            
            row.createCell(4).setCellValue(expense.getPaymentMethod().name());
            row.createCell(5).setCellValue(expense.getNotes() != null ? expense.getNotes() : "");
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    private void createCategorySheet(Sheet sheet, Workbook workbook, MonthlyReportResponse report) {
        CellStyle headerStyle = createHeaderStyle(workbook);
        CellStyle currencyStyle = createCurrencyStyle(workbook);

        int rowNum = 0;

        // Header
        Row headerRow = sheet.createRow(rowNum++);
        headerRow.createCell(0).setCellValue("Category");
        headerRow.createCell(1).setCellValue("Amount");
        headerRow.getCell(0).setCellStyle(headerStyle);
        headerRow.getCell(1).setCellStyle(headerStyle);

        // Data rows
        for (Map.Entry<String, BigDecimal> entry : report.getExpensesByCategory().entrySet()) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(entry.getKey());
            
            Cell amountCell = row.createCell(1);
            amountCell.setCellValue(entry.getValue().doubleValue());
            amountCell.setCellStyle(currencyStyle);
        }

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
    }

    private CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        return style;
    }

    private CellStyle createCurrencyStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        DataFormat format = workbook.createDataFormat();
        style.setDataFormat(format.getFormat("$#,##0.00"));
        return style;
    }

    private CellStyle createDateStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        DataFormat format = workbook.createDataFormat();
        style.setDataFormat(format.getFormat("yyyy-mm-dd"));
        return style;
    }

    private void createRow(Sheet sheet, int rowNum, String label, Object value) {
        Row row = sheet.createRow(rowNum);
        row.createCell(0).setCellValue(label);
        if (value instanceof String) {
            row.createCell(1).setCellValue((String) value);
        } else if (value instanceof Integer) {
            row.createCell(1).setCellValue((Integer) value);
        }
    }

    private void createRow(Sheet sheet, int rowNum, String label, double value, CellStyle style) {
        Row row = sheet.createRow(rowNum);
        row.createCell(0).setCellValue(label);
        Cell valueCell = row.createCell(1);
        valueCell.setCellValue(value);
        valueCell.setCellStyle(style);
    }
}
