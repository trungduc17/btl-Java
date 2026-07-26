package duan.sportify.admin.utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import duan.sportify.admin.models.Booking;
import duan.sportify.admin.models.BookingDetail;

import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.List;

public class PDFExporter {
    
    public static boolean exportBookingReceipt(String dest, Booking booking, List<BookingDetail> details) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(dest));
            document.open();

            // Setup fonts
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

            // Add Title
            Paragraph title = new Paragraph("BOOKING RECEIPT - SPORTIFY", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            // Add Booking Info
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            document.add(new Paragraph("Booking ID: " + booking.getBookingId(), normalFont));
            document.add(new Paragraph("Customer (Username): " + booking.getUsername(), normalFont));
            document.add(new Paragraph("Phone: " + booking.getPhone(), normalFont));
            document.add(new Paragraph("Booking Date: " + sdf.format(booking.getBookingDate()), normalFont));
            document.add(new Paragraph("Status: " + booking.getBookingStatus(), normalFont));
            document.add(new Paragraph("Total Price: " + booking.getBookingPrice() + " VND", normalFont));
            document.add(new Paragraph(" "));

            // Add Details Table
            PdfPTable table = new PdfPTable(4); // 4 columns
            table.setWidthPercentage(100);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(10f);

            // Table Header
            String[] headers = {"Field ID", "Time Slot", "Play Date", "Price"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                table.addCell(cell);
            }

            // Table Rows
            SimpleDateFormat dateOnly = new SimpleDateFormat("dd/MM/yyyy");
            for (BookingDetail detail : details) {
                table.addCell(new PdfPCell(new Phrase(String.valueOf(detail.getFieldId()), normalFont)));
                table.addCell(new PdfPCell(new Phrase(detail.getTimeSlot(), normalFont)));
                table.addCell(new PdfPCell(new Phrase(dateOnly.format(detail.getPlayDate()), normalFont)));
                table.addCell(new PdfPCell(new Phrase(String.valueOf(detail.getPrice()), normalFont)));
            }

            document.add(table);
            document.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
