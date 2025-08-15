package model;
/**
 * Represents an earning entry with a date, amount, and ID.
 */
public class Earning {    private String date;
    private double money;
    private int ide;

    /**
     * Gets the date of the earning.
     *
     * @return the date of the earning
     */
    // Getters and setters
    public String getDate() {
        return date;
    }
    /**
     * Sets the date of the earning.
     *
     * @param date the date to set
     */
    public void setDate(String date) {
        this.date = date;
    }
    // Getters and setters
    /**
     * Gets the ID of the earning.
     *
     * @return the ID of the earning
     */
    public int getIde() {
        return ide;
    }
    /**
     * Sets the ID of the earning.
     *
     * @param ide the ID to set
     */
    public void setIde(int ide) {
        this.ide = ide;
    }
    /**
     * Gets the amount of money earned.
     *
     * @return the amount of money earned
     */
    public double getEarnings() {
        return money;
    }
    /**
     * Sets the amount of money earned.
     *
     * @param earnings the amount of money to set
     */
    public void setEarnings(double earnings) {
        money = earnings;
    }
}
