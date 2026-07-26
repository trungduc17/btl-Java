package duan.sportify.admin.models;

import java.util.Date;

public class Booking {
    private int bookingId;
    private String username;
    private Date bookingDate;
    private double bookingPrice;
    private String phone;
    private String note;
    private String bookingStatus;

    public Booking() {
    }

    public Booking(int bookingId, String username, Date bookingDate, double bookingPrice, String phone, String note, String bookingStatus) {
        this.bookingId = bookingId;
        this.username = username;
        this.bookingDate = bookingDate;
        this.bookingPrice = bookingPrice;
        this.phone = phone;
        this.note = note;
        this.bookingStatus = bookingStatus;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }

    public double getBookingPrice() { return bookingPrice; }
    public void setBookingPrice(double bookingPrice) { this.bookingPrice = bookingPrice; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
}
