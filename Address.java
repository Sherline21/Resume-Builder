public class Address {
    String city;
    String state;

    Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    void displayAddress() {
        System.out.println("City: " + city);
        System.out.println("State: " + state);
    }
}