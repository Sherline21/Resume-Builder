public class Education {

    String degree;
    String college;
    int year;
    double cgpa;

    public Education(String degree, String college, int year, double cgpa) {
        this.degree = degree;
        this.college = college;
        this.year = year;
        this.cgpa = cgpa;
    }

    public void displayEducation() {
        System.out.println("Education:");
        System.out.println("Degree  : " + degree);
        System.out.println("College : " + college);
        System.out.println("Year    : " + year);
        System.out.println("CGPA    : " + cgpa);
    }
}