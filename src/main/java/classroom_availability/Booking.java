package classroom_availability;

public class Booking {

    private String facultyName;
    private String classroom;
    private String bookingDate;
    private String startTime;
    private String endTime;
    private String purpose;
    private String status;

    public Booking(String facultyName, String classroom,
                   String bookingDate, String startTime,
                   String endTime, String purpose) {

        this.facultyName = facultyName;
        this.classroom = classroom;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.purpose = purpose;
        this.status = "Pending Approval";
    }

    public String getFacultyName() {
        return facultyName;
    }

    public String getClassroom() {
        return classroom;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getPurpose() {
        return purpose;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}