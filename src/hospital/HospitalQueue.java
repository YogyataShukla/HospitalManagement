package hospital;

import java.util.LinkedList;
import java.util.Queue;

public class HospitalQueue {

    private Queue<Patient> patientQueue = new LinkedList<>();

    // Add patient to queue
    public void addToQueue(Patient patient) {
        patientQueue.add(patient);
        System.out.println("Patient added to waiting queue.");
    }

    // Serve next patient
    public void serveNextPatient() {
        if (patientQueue.isEmpty()) {
            System.out.println("No patients in queue.");
            return;
        }

        Patient p = patientQueue.poll();
        System.out.println("Now serving: " + p);
    }

    // View waiting queue
    public void viewQueue() {
        if (patientQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("Patients in waiting queue:");
        for (Patient p : patientQueue) {
            System.out.println(p);
        }
    }
}