public class Resumeprinter {
    String name;
    String email;
    String phone;
    String objective;

    Education education;
    Address address;

    Resumeprinter(String name, String email, String phone, String objective,
           Education education, Address address) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.objective = objective;
        this.education = education;
        this.address = address;
    }

    void displayResume() {

        System.out.println("\n==============================");
        System.out.println("          RESUME");
        System.out.println("==============================");

        System.out.println("\nPERSONAL DETAILS");
        System.out.println("----------------");
        System.out.println("Name     : " + name);
        System.out.println("Email    : " + email);
        System.out.println("Phone    : " + phone);

        System.out.println("\nCAREER OBJECTIVE");
        System.out.println("----------------");
        System.out.println(objective);

        System.out.println("\nEDUCATION");
        System.out.println("----------------");
        education.displayEducation();

        System.out.println("\nADDRESS");
        System.out.println("----------------");
        address.displayAddress();
    }
}