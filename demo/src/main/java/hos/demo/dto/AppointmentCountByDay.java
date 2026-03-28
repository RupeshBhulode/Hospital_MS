package hos.demo.dto;

public class AppointmentCountByDay {
    private String day;        // e.g., "Monday", "Friday"
    private String date;       // e.g., "2026-01-27"
    private int count;

    public AppointmentCountByDay(String day, String date, int count) {
        this.day = day;
        this.date = date;
        this.count = count;
    }

    // Getters and Setters
    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}