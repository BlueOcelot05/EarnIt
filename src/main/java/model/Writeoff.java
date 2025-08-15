package model;

public class Writeoff {
    private String date;
    private double money;
    private String description;
    private int ids;


    // Getters and setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getEarnings() {
        return money;
    }
    public void setIds(int ids) {
        this.ids = ids;
    }
    public int getIds() {
        return ids;
    }

    public void setEarnings(double earnings) {
        money = earnings;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


}