public class Resume {

    private Person person;
    private Education education;
    private Address address;
    private Skills skills;
    private Projects projects;
    private Experience experience;
    private Certification certification;
    private Language language;

    public Resume(Person person,
                  Education education,
                  Address address,
                  Skills skills,
                  Projects projects,
                  Experience experience,
                  Certification certification,
                  Language language) {

        this.person = person;
        this.education = education;
        this.address = address;
        this.skills = skills;
        this.projects = projects;
        this.experience = experience;
        this.certification = certification;
        this.language = language;
    }

    public Person getPerson() {
        return person;
    }

    public Education getEducation() {
        return education;
    }

    public Address getAddress() {
        return address;
    }

    public Skills getSkills() {
        return skills;
    }

    public Projects getProjects() {
        return projects;
    }

    public Experience getExperience() {
        return experience;
    }

    public Certification getCertification() {
        return certification;
    }

    public Language getLanguage() {
        return language;
    }
}