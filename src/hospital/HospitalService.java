package hospital;

import java.util.ArrayList;
import java.util.Iterator;

public class HospitalService {

    private ArrayList<Patient> patients = new ArrayList<>();

    // Add patient
    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Patient added successfully.");
    }

    // View all patients
    public void viewAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patient records found.");
            return;
        }

        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    // Search patient by ID
    public Patient searchPatientById(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Update patient
    public boolean updatePatient(int id, String name, int age, String disease) {
        Patient p = searchPatientById(id);
        if (p != null) {
            p.setName(name);
            p.setAge(age);
            p.setDisease(disease);
            return true;
        }
        return false;
    }

    // Delete patient
    public boolean deletePatient(int id) {
        Iterator<Patient> iterator = patients.iterator();
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }
}