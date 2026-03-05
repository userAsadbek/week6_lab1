public class Student extends Person {

private Status status;
    public Student() {}

    public Student(String name, String address, int number, String email, Status status) {
        super(name, address, number, email);
        this.status = status;
    }

    public Student(Status status) {
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return  super.toString()+ " , Student{" +
                "status=" + status +
                '}';
    }
}
