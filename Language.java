import java.util.ArrayList;

public class Language {

    private ArrayList<String> languages;

    public Language() {
        languages = new ArrayList<>();
    }

    public void addLanguage(String language) {
        languages.add(language);
    }

    public void displayLanguages() {
        System.out.println("Languages:");
        for (String lang : languages) {
            System.out.println("- " + lang);
        }
    }
}
