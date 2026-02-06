package hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        HospitalService service = new HospitalService();
        HospitalQueue queue = new HospitalQueue();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Add Patient to Queue");
            System.out.println("7. Serve Next Patient");
            System.out.println("8. View Waiting Queue");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    Patient p = new Patient(id, name, age, disease);
                    service.addPatient(p);
                    break;

                case 2:
                    service.viewAllPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID to search: ");
                    int searchId = sc.nextInt();

                    Patient found = service.searchPatientById(searchId);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Patient ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new Disease: ");
                    String newDisease = sc.nextLine();

                    boolean updated = service.updatePatient(updateId, newName, newAge, newDisease);
                    System.out.println(updated ? "Patient updated successfully." : "Patient not found.");
                    break;

                case 5:
                    System.out.print("Enter Patient ID to delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = service.deletePatient(deleteId);
                    System.out.println(deleted ? "Patient deleted successfully." : "Patient not found.");
                    break;

                case 6:
                    System.out.print("Enter Patient ID to add to queue: ");
                    int queueId = sc.nextInt();

                    Patient qp = service.searchPatientById(queueId);
                    if (qp != null) {
                        queue.addToQueue(qp);
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 7:
                    queue.serveNextPatient();
                    break;

                case 8:
                    queue.viewQueue();
                    break;

                case 9:
                    System.out.println("Exiting system. Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}