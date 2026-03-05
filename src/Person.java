public class Person {
private String name;
private String address;
private int number;
private String email;

    public Person(String name,String address, int number, String email) {
        this.address = address;
        this.name=name;
        this.number=number;
        this.email=email;
    }
    public Person(){ }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }


    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", number=" + number +
                ", email='" + email + '\'' +
                '}';
    }
}
