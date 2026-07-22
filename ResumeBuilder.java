public class ResumeBuilder {

    private Person person;
    private Education education;
    private Address address;
    private Skills skills;
    private Projects projects;
    private Experience experience;
    private Certification certification;
    private Language language;


    public ResumeBuilder setPerson(Person person) {
        this.person = person;
        return this;
    }

    public ResumeBuilder setEducation(Education education) {
        this.education = education;
        return this;
    }

    public ResumeBuilder setAddress(Address address) {
        this.address = address;
        return this;
    }

    public ResumeBuilder setSkills(Skills skills) {
        this.skills = skills;
        return this;
    }

    public ResumeBuilder setProjects(Projects projects) {
        this.projects = projects;
        return this;
    }

    public ResumeBuilder setExperience(Experience experience) {
        this.experience = experience;
        return this;
    }

    public ResumeBuilder setCertification(Certification certification) {
        this.certification = certification;
        return this;
    }

    public ResumeBuilder setLanguage(Language language) {
        this.language = language;
        return this;
    }


    public Resume build() {

        return new Resume(
                person,
                education,
                address,
                skills,
                projects,
                experience,
                certification,
                language
        );
    }
}