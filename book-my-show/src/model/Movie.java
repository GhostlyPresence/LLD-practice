package model;

public class Movie {
    private final String id;
    private final String title;
    private final int runTimeInMinutes;

    public Movie(String id, int runTimeInMinutes, String title) {
        this.runTimeInMinutes = runTimeInMinutes;
        this.title = title;
        this.id = id;
    }

    public int getRunTimeInMinutes() {
        return runTimeInMinutes;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }
}
