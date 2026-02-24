package model;

public class Project {

    private int id;
    private String title;
    private int deadline;
    private double revenue;
    private double score;

    public Project(int id, String title, int deadline, double revenue) {
        this.id = id;
        this.title = title;
        this.deadline = deadline;
        this.revenue = revenue;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getDeadline() {
        return deadline;
    }

    public double getRevenue() {
        return revenue;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}