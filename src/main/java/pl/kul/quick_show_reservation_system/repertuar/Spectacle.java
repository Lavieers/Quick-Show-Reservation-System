package pl.kul.quick_show_reservation_system.repertuar;

public class Spectacle {
    private String title;
    private String date;
    private String time;
    private String director;
    private String duration;
    private String description;

    public Spectacle(String title, String date, String time,
                     String director, String duration, String description) {
        this.title = title;
        this.date = date;
        this.time = time;
        this.director = director;
        this.duration = duration;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getDirector() {
        return director;
    }

    public String getDuration() {
        return duration;
    }

    public String getDescription() {
        return description;
    }
}
