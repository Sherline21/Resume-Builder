import java.util.ArrayList;

public class Projects {
    ArrayList<String> projects;

    Projects() {
        projects = new ArrayList<>();
    }

    void addProject(String project) {
        projects.add(project);
    }

    void displayProjects() {
        System.out.println("Projects:");

        for (String project : projects) {
            System.out.println("- " + project);
        }
    }
}