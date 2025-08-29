package utilities;
 
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
 
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
public class ExcelWriter {
	public static ThreadLocal<List<String[]>> MainDetails = ThreadLocal.withInitial(ArrayList::new);
    public static void writeMessage(String message, String fileName, String sheetName) {
        Workbook workbook;
        File file = new File(fileName);
        LocalDateTime currentDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String formattedDateTime = currentDateTime.format(formatter);
 
        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                workbook = new XSSFWorkbook(fis);
            } catch (IOException e) {
                System.err.println("Error opening existing Excel file: " + fileName);
                e.printStackTrace();
                return;
            }
        } else {
            workbook = new XSSFWorkbook();
        }
 
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            sheet = workbook.createSheet(sheetName);
        }
 
        int rowNum = sheet.getPhysicalNumberOfRows();
        if (rowNum == 0) {
            Row headerRow = sheet.createRow(0);
            Cell headerCell1 = headerRow.createCell(0);
            headerCell1.setCellValue("Scenario");
            Cell headerCell2 = headerRow.createCell(1);
            headerCell2.setCellValue("Date Of Test");
            Cell headerCell3 = headerRow.createCell(2);
            headerCell3.setCellValue("Status");
            Cell headerCell4 = headerRow.createCell(3);
            headerCell4.setCellValue("Result");
            rowNum++;
        }
        Row row = sheet.createRow(rowNum);
        String[] parts = message.split(" - ", 3); 
        String scenarioName = parts.length > 0 ? parts[0] : "";
        String scenarioStatus = parts.length > 1 ? parts[1] : "";
        String scenarioResult = parts.length > 2 ? parts[2] : "";
 
        Cell scenarioCell = row.createCell(0);
        scenarioCell.setCellValue(scenarioName);
        Cell dateCell = row.createCell(1);
        dateCell.setCellValue(formattedDateTime);
 
        Cell statusCell = row.createCell(2);
        statusCell.setCellValue(scenarioStatus);
        Cell resultCell = row.createCell(3);
        resultCell.setCellValue(scenarioResult);
        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setVerticalAlignment(VerticalAlignment.TOP);
        cellStyle.setWrapText(true);

        resultCell.setCellStyle(cellStyle);
 
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            workbook.write(fos);
        } catch (IOException e) {
            System.err.println("Error writing to Excel file: " + fileName);
            e.printStackTrace();
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}