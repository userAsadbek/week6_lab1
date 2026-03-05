import java.time.LocalDate;

public class Faculty extends Employee {
    private String officeh;
    private String rank;

    public Faculty(String name, String address, int number, String email,
                   String office, double salary, LocalDate hired,
                   String officeh, String rank) {

        super(name, address, number, email, office, salary, hired);
        this.officeh = officeh;
        this.rank = rank;
    }

    public String getOfficeh() {
        return officeh;
    }

    public void setOfficeh(String officeh) {
        this.officeh = officeh;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return  super.toString()+ ", Faculty{" +
                "officeh='" + officeh + '\'' +
                ", rank='" + rank + '\'' +
                '}';
    }
}
