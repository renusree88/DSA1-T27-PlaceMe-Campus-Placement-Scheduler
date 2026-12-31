
import java.util.ArrayList;
import java.util.Scanner;

class PlacementDrive {
    String companyName;
    String role;
    String date;

    PlacementDrive(String companyName, String role, String date) {
        this.companyName = companyName;
        this.role = role;
        this.date = date;
    }

    void display() {
        System.out.println("Company: " + companyName);
        System.out.println("Role: " + role);
        System.out.println("Date: " + date);
        System.out.println("----------------------");
    }
}

public class Placeme {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<PlacementDrive> drives = new ArrayList<>();
        ArrayList<String> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== PLACEME =====");
            System.out.println("Campus Placement Scheduler");

            System.out.println("1. Add Placement Drive");
            System.out.println("2. View Placement Drives");
            System.out.println("3. Register for Placement");
            System.out.println("4. View Registered Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter company name: ");
                    String company = sc.nextLine();

                    System.out.print("Enter job role: ");
                    String role = sc.nextLine();

                    System.out.print("Enter placement date: ");
                    String date = sc.nextLine();

                    drives.add(new PlacementDrive(company, role, date));

                    System.out.println("Placement drive added successfully!");
                    break;

                case 2:
                    if (drives.isEmpty()) {
                        System.out.println("No placement drives available.");
                    } else {
                        for (int i = 0; i < drives.size(); i++) {
                            System.out.println("Drive " + (i + 1));
                            drives.get(i).display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter company name: ");
                    String selectedCompany = sc.nextLine();

                    students.add(name + " - " + selectedCompany);

                    System.out.println("Registration successful!");
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("Registered Students:");
                        for (String student : students) {
                            System.out.println(student);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Placeme!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
