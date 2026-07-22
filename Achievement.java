import java.util.ArrayList;

public class Achievement {

    private ArrayList<String> achievements;

    public Achievement() {
        achievements = new ArrayList<>();
    }

    public void addAchievement(String achievement) {
        achievements.add(achievement);
    }

    public void displayAchievements() {
        System.out.println("Achievements:");

        for (String achievement : achievements) {
            System.out.println("- " + achievement);
        }
    }
}
