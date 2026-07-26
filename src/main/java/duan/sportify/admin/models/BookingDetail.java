package duan.sportify.admin.models;

import java.util.Date;

public class BookingDetail {
    private int bookingDetailId;
    private int bookingId;
    private String timeSlot;
    private Date playDate;
    private int fieldId;
    private double price;

    public BookingDetail() {
    }

    public BookingDetail(int bookingDetailId, int bookingId, String timeSlot, Date playDate, int fieldId, double price) {
        this.bookingDetailId = bookingDetailId;
        this.bookingId = bookingId;
        this.timeSlot = timeSlot;
        this.playDate = playDate;
        this.fieldId = fieldId;
        this.price = price;
    }

    public int getBookingDetailId() { return bookingDetailId; }
    public void setBookingDetailId(int bookingDetailId) { this.bookingDetailId = bookingDetailId; }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }

    public Date getPlayDate() { return playDate; }
    public void setPlayDate(Date playDate) { this.playDate = playDate; }

    public int getFieldId() { return fieldId; }
    public void setFieldId(int fieldId) { this.fieldId = fieldId; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
