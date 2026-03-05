public class Vehicle {

    private String manufacturer;
    private int cylinders;
    private Person owner; // using the Person class you defined before

    // Default constructor
    public Vehicle() {}

    // Parameterized constructor
    public Vehicle(String manufacturer, int cylinders, Person owner) {
        this.manufacturer = manufacturer;
        this.cylinders = cylinders;
        this.owner = owner;
    }

    // Getters and Setters
    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getCylinders() {
        return cylinders;
    }

    public void setCylinders(int cylinders) {
        this.cylinders = cylinders;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    // equals method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Vehicle other = (Vehicle) obj;
        return cylinders == other.cylinders &&
                manufacturer.equals(other.manufacturer) &&
                (owner != null ? owner.equals(other.owner) : other.owner == null);
    }

    // toString method
    @Override
    public String toString() {
        return "Vehicle{" +
                "manufacturer='" + manufacturer + '\'' +
                ", cylinders=" + cylinders +
                ", owner=" + owner +
                '}';
    }
}
