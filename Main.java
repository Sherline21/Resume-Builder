import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RESUME BUILDER =====");


        // Personal Details
        System.out.print("Enter Name: ");
        String name = sc.nextLine();


        String email;
        while(true) {
            System.out.print("Enter Email: ");
            email = sc.nextLine();

            if(email.contains("@") && email.contains(".")) {
                break;
            }
            else {
                System.out.println("Invalid Email!");
            }
        }

        String phone;
        while(true) {
            System.out.print("Enter Phone: ");
            phone = sc.nextLine();

            if(phone.matches("\\d{10}")) {
                break;
            }
            else {
                System.out.println("Phone number must contain 10 digits!");
            }
        }



        // Education
        System.out.println("\n--- Education Details ---");

        System.out.print("Enter Degree: ");
        String degree = sc.nextLine();

        System.out.print("Enter College: ");
        String college = sc.nextLine();


        String year;
        while(true) {
            System.out.print("Enter Graduation Year: ");
            year = sc.nextLine();
            if(year.matches("\\d{4}")) {
                break;
            }
            else {
                System.out.println("Year must contain 4 digits!");
            }
        }
        String cgpa;

while(true) {

    System.out.print("Enter CGPA (0-10): ");
    cgpa = sc.nextLine();

    try {

        double value = Double.parseDouble(cgpa);

        if(value >= 0 && value <= 10) {
            break;
        }
        else {
            System.out.println("CGPA must be between 0 and 10!");
        }

    }
    catch(Exception e) {
        System.out.println("Enter valid CGPA!");
    }
}

        // Skills
        ArrayList<String> skills = new ArrayList<>();

        System.out.print("\nHow many Skills: ");
        int skillCount = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<skillCount;i++) {
            System.out.print("Enter Skill: ");
            skills.add(sc.nextLine());
        }



        // Projects
        ArrayList<String> projects = new ArrayList<>();

        System.out.print("\nHow many Projects: ");
        int projectCount = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<projectCount;i++) {
            System.out.print("Enter Project: ");
            projects.add(sc.nextLine());
        }



        // Certificates
        ArrayList<String> certificates = new ArrayList<>();

        System.out.print("\nHow many Certificates: ");
        int certCount = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<certCount;i++) {
            System.out.print("Enter Certificate: ");
            certificates.add(sc.nextLine());
        }



        // Languages
        ArrayList<String> languages = new ArrayList<>();

        System.out.print("\nHow many Languages: ");
        int langCount = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<langCount;i++) {
            System.out.print("Enter Language: ");
            languages.add(sc.nextLine());
        }



        System.out.print("\nEnter Experience: ");
        String experience = sc.nextLine();



        displayResume(name,email,phone,degree,college,
                year,cgpa,skills,projects,
                certificates,languages,experience);



        // Update Menu
        while(true) {

            System.out.println("\n===== UPDATE MENU =====");
            System.out.println("1. Update Name");
            System.out.println("2. Update Email");
            System.out.println("3. Update Phone");
            System.out.println("4. Add Skill");
            System.out.println("5. Add Project");
            System.out.println("6. Add Certificate");
            System.out.println("7. Add Language");
            System.out.println("8. Update Experience");
            System.out.println("9. Display Resume");
            System.out.println("10. Exit");


            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();



            switch(choice) {


                case 1:
                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();
                    break;



                case 2:
                    while(true) {

                        System.out.print("Enter New Email: ");
                        email = sc.nextLine();

                        if(email.contains("@") && email.contains(".")) {
                            break;
                        }
                        else {
                            System.out.println("Invalid Email!");
                        }
                    }
                    break;



                case 3:
                    while(true) {

                        System.out.print("Enter New Phone: ");
                        phone = sc.nextLine();

                        if(phone.matches("\\d{10}")) {
                            break;
                        }
                        else {
                            System.out.println("Phone must contain 10 digits!");
                        }
                    }
                    break;



                case 4:
                    System.out.print("Enter New Skill: ");
                    skills.add(sc.nextLine());
                    break;



                case 5:
                    System.out.print("Enter New Project: ");
                    projects.add(sc.nextLine());
                    break;



                case 6:
                    System.out.print("Enter New Certificate: ");
                    certificates.add(sc.nextLine());
                    break;



                case 7:
                    System.out.print("Enter New Language: ");
                    languages.add(sc.nextLine());
                    break;



                case 8:
                    System.out.print("Enter New Experience: ");
                    experience = sc.nextLine();
                    break;



                case 9:
                    displayResume(name,email,phone,degree,college,
                            year,cgpa,skills,projects,
                            certificates,languages,experience);
                    break;



                case 10:
                    System.out.println("Resume Saved Successfully!");
                    sc.close();
                    return;



                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }





    public static void displayResume(String name,String email,
            String phone,String degree,String college,
            String year,String cgpa,
            ArrayList<String> skills,
            ArrayList<String> projects,
            ArrayList<String> certificates,
            ArrayList<String> languages,
            String experience) {


        System.out.println("\n========== RESUME ==========");


        System.out.println("Name : " + name);
        System.out.println("Email : " + email);
        System.out.println("Phone : " + phone);


        System.out.println("\nEducation:");
        System.out.println("Degree : " + degree);
        System.out.println("College : " + college);
        System.out.println("Year : " + year);
        System.out.println("CGPA : " + cgpa);



        System.out.println("\nSkills:");
        for(String s: skills)
            System.out.println("- " + s);



        System.out.println("\nProjects:");
        for(String p: projects)
            System.out.println("- " + p);



        System.out.println("\nCertificates:");
        for(String c: certificates)
            System.out.println("- " + c);



        System.out.println("\nLanguages:");
        for(String l: languages)
            System.out.println("- " + l);



        System.out.println("\nExperience:");
        System.out.println(experience);


        System.out.println("============================");
    }
}