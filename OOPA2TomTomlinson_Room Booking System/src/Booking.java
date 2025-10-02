import java.util.Date;
import java.util.ArrayList;

// Class representing a booking
class Booking {
    private int bookingID;
    private int roomID;
    private Date date;
    private String time;
    private String contactPerson;
    private String contactEmail;
    private String contactPhone;

    // Method to get booking details by ID
    public static Booking getBookingDetailsByID(int bookingID, ArrayList<Booking> bookingList) {
        for (Booking booking : bookingList) {
            if (booking.getBookingID() == bookingID) {
                return booking; // Return the booking if found
            }
        }
        return null; // Return null if booking with given ID is not found
    }

    // Constructor
    public Booking(int bookingID, int roomID, Date date, String time, String contactPerson, String contactEmail, String contactPhone) {
        this.bookingID = bookingID;
        this.roomID = roomID;
        this.date = date;
        this.time = time;
        this.contactPerson = contactPerson;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
    }

    // Getters and setters
    public int getBookingID() {
        return bookingID;
    }

    public void setBookingID(int bookingID) {
        this.bookingID = bookingID;
    }

    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }
}
