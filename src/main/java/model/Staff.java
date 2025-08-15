package model;

public class Staff extends User {
    private String position;
    private double salary;

    public Staff(Integer id, String name, String email, int age, String position, double salary) {
        super(id,name, email, age);
        this.position = position;
        this.salary = salary;
    }

    // Getters and setters for position and salary
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Staff{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", age=" + getAge() +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                '}';
    }
}
