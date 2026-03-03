import java.time.LocalDate;

public class Staff extends Employee {//problem 1
    private String title;

    public Staff(String name, String address, String phone, String email, String office, double salary, LocalDate dateHired, String title) {
        super(name, address, phone, email, office, salary, dateHired);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Staff: " + getName() + " (" + title + ")";
    }

}