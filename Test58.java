import java.util.Optional;

class Address {

    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student {

    Address address;

    Student(Address address) {
        this.address = address;
    }

    Optional<Address> getAddress() {
        return Optional.ofNullable(address);
    }
}

public class Test58 {

    public static void main(String[] args) {

        Student student = new Student(
                new Address("Chennai")
        );

        String city = Optional.of(student)
                .flatMap(Student::getAddress)
                .map(address -> address.city)
                .orElse("Unknown");

        System.out.println(city);
    }
}