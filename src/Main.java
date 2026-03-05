
        import java.time.LocalDate;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
        public class Main {
    public static void main(String[] args) {
        Person person = new Person("Ali", "Tashkent", 99890, "ali@mail.com");
        System.out.println("Person Example:");
        System.out.println(person);
        System.out.println();

        // 2️⃣ Student
        Student student = new Student("Sami", "Tashkent", 11223, "sami@mail.com", Status.JUNIOR);
        System.out.println("Student Example:");
        System.out.println(student);
        System.out.println();

        // 3️⃣ Employee
        Employee employee = new Employee(
                "John",
                "New York",
                12345,
                "john@mail.com",
                "IT Office",
                5000,
                LocalDate.of(2023, 5, 10)
        );
        System.out.println("Employee Example:");
        System.out.println(employee);
        System.out.println();

        // 4️⃣ Faculty
        Faculty faculty = new Faculty(
                "Dr. Smith",
                "Los Angeles",
                54321,
                "smith@mail.com",
                "Science Office",
                7000,
                LocalDate.of(2020, 8, 15),
                "10:00–12:00",
                "Professor"
        );
        System.out.println("Faculty Example:");
        System.out.println(faculty);
        System.out.println();

        // 5️⃣ Staff
        Staff staff = new Staff(
                "Mary",
                "London",
                67890,
                "mary@mail.com",
                "Admin Office",
                4000,
                LocalDate.of(2021, 6, 1),
                "HR Manager"
        );
        System.out.println("Staff Example:");
        System.out.println(staff);
        System.out.println();

        // ✅ Demonstrate setters/getters
        student.setStatus(Status.SENIOR);
        System.out.println("Updated Student Status:");
        System.out.println(student.getStatus());



                // Create a Person object to be the owner
                Person owner1 = new Person("Ali", "Tashkent", 99890, "ali@mail.com");
                Person owner2 = new Person("Sami", "Tashkent", 11223, "sami@mail.com");

                // 1️⃣ Vehicle
                Vehicle vehicle = new Vehicle("Toyota", 4, owner1);
                System.out.println("Vehicle Example:");
                System.out.println(vehicle);
                System.out.println();

                // 2️⃣ Truck
                Truck truck1 = new Truck("Ford", 6, owner2, 5.5, 2.0);
                Truck truck2 = new Truck("Ford", 6, owner2, 5.5, 2.0); // identical for equals test
                System.out.println("Truck Example:");
                System.out.println(truck1);
                System.out.println();

                // 3️⃣ Test equals method
                System.out.println("truck1 equals truck2? " + truck1.equals(truck2));
                System.out.println("vehicle equals truck1? " + vehicle.equals(truck1));
                System.out.println();

                // 4️⃣ Demonstrate getters and setters
                truck1.setLoadCapacity(6.0);
                System.out.println("Updated truck1 load capacity: " + truck1.getLoadCapacity());
            }
        }

