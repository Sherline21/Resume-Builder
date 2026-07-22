import java.util.ArrayList;

public class Skills {
    ArrayList<String> skills;

    Skills() {
        skills = new ArrayList<>();
    }

    void addSkill(String skill) {
        skills.add(skill);
    }

    void displaySkills() {
        System.out.println("Skills:");
        for (String skill : skills) {
            System.out.println("- " + skill);
        }
    }
}