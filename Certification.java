import java.util.ArrayList;

public class Certification {

    private ArrayList<String> certifications;

    public Certification() {
        certifications = new ArrayList<>();
    }

    public void addCertification(String certification) {
        certifications.add(certification);
    }

    public void displayCertifications() {
        System.out.println("Certifications:");
        for (String cert : certifications) {
            System.out.println("- " + cert);
        }
    }
}