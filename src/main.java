import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Student Information System ===");

        System.out.print("Enter student's name: ");
        String name = input.nextLine();
        System.out.print("Enter student's age: ");
        int age = input.nextInt();
        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();
        System.out.print("Enter credits completed: ");
        int credits = input.nextInt();
        System.out.print("Does student have financial aid? (true/false): ");
        boolean hasAid = input.nextBoolean();


        // TODO: you do the rest.
        boolean resident = input.nextBoolean();
        // gpa is a double, credits is an int, resident is a boolean, so is financial aid

        System.out.println();

        System.out.println("=== STUDENT REPORT ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Credits: " + credits);
        if (resident) {
            System.out.println("Resident: Yes");
        } else {
            System.out.println("Resident: No");
        }
        // TODO: similar for aid.
        if (hasAid) {
            System.out.println("Financial Aid: Yes");
        } else {
            System.out.println("Financial Aid: No");
        }

        System.out.println();

        int standing = 0;
        if (gpa >= 3.5) {
            standing = 4;
        } else if (gpa >= 2.0) {
            standing = 3;
        }// TODO: this for 2 and 1.  use else for 1.
        if (gpa >= 1.5) {
            standing = 2;
        } else if (gpa >= 0.5) {
            standing = 1;

            if (standing == 4) {
                System.out.println("Academic Standing: Dean's List");
            } else if (standing == 3) {
                System.out.println("Academic Standing: Good Standing");
            } // TODO: do 2 and 1. use else for 1
            if (standing == 2) {
            System.out.println("Academic Standing: Academic Warning");
            } else if (standing == 1) {
            System.out.println("Academic Standing: Academic Probation");


            int grade = 0;
            if (credits >= 90) {
                grade = 12;
            } else if (credits >= 60) {
                grade = 11;
            }// TODO: this for 10 and 9.  use else for 9.
            if (credits >=59) {
                grade = 10;
            } else if (credits >=29)
                grade = 9;

            if (grade == 12) {
                System.out.println("Class Level: Senior");
            } else if (grade == 11) {
                System.out.println("Class Level: Junior");
            }
                if (grade == 10) {
                    System.out.println("Class Level: Sophmore");
                } else if (grade == 9) {
                    System.out.println("Class Level: Freshman");
                }


            System.out.println();

            System.out.println("=== ELIGIBILITY STATUS ===");
            if (standing == 4 && grade >= 11 && credits >= 60) {
                System.out.println("Honor Society: Eligible");
            } else {
                System.out.println("Honor Society: Not Eligible");
            }

            if (credits >= 120 && gpa > 2.0) {
                System.out.println("Graduation: Eligible");
            } else {
                System.out.println("Graduation: Not Eligible (needs 120 more credits)");
            }



        }

    }
}}