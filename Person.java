public class Person {

    String name;
    String email;
    String phone;

    Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    void displayPerson() {
        System.out.println("PERSONAL DETAILS");
        System.out.println("----------------");
        System.out.println("Name  : " + name);
        System.out.println("Email : " + email);
        System.out.println("Phone : " + phone);
    }
}