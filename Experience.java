import java.util.ArrayList;

public class Experience {
    ArrayList<String> experiences;

    Experience() {
        experiences = new ArrayList<>();
    }

    void addExperience(String experience) {
        experiences.add(experience);
    }

    void displayExperience() {
        System.out.println("Experience:");

        for (String exp : experiences) {
            System.out.println("- " + exp);
        }
    }
}