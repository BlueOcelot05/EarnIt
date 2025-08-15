package model;

public class Student extends User {
    private String major;
    private int year;

    public Student(Integer id, String name, String email, int age, String major, int year) {
        super(id, name, email, age); // Passing id, name, email, and age to superclass constructor
        this.major = major;
        this.year = year;
    }

    // Getters and setters for major and year
    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", age=" + getAge() +
                ", major='" + major + '\'' +
                ", year=" + year +
                '}';
    }
}
