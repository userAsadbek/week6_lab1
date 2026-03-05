public class Truck extends Vehicle {

    private double loadCapacity;   // in tons
    private double towingCapacity; // in tons

    // Default constructor
    public Truck() {}

    // Parameterized constructor
    public Truck(String manufacturer, int cylinders, Person owner,
                 double loadCapacity, double towingCapacity) {
        super(manufacturer, cylinders, owner);
        this.loadCapacity = loadCapacity;
        this.towingCapacity = towingCapacity;
    }

    // Getters and Setters
    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    public double getTowingCapacity() {
        return towingCapacity;
    }

    public void setTowingCapacity(double towingCapacity) {
        this.towingCapacity = towingCapacity;
    }

    // equals method
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false; // check Vehicle part
        if (getClass() != obj.getClass()) return false;

        Truck other = (Truck) obj;
        return Double.compare(loadCapacity, other.loadCapacity) == 0 &&
                Double.compare(towingCapacity, other.towingCapacity) == 0;
    }

    // toString method
    @Override
    public String toString() {
        return super.toString() + ", Truck{" +
                "loadCapacity=" + loadCapacity +
                ", towingCapacity=" + towingCapacity +
                '}';
    }
}