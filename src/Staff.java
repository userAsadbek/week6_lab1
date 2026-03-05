import java.time.LocalDate;

public class Staff extends Employee{
private String title;



        public Staff(String name, String address, int number, String email,
                       String office, double salary, LocalDate hired,
                       String title) {

            super(name, address, number, email, office, salary, hired);
            this.title=title;
        }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return super.toString()+", Staff{" +
                "title='" + title + '\'' +
                '}';
    }
}
