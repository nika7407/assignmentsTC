package hexlet.code.classes;

import java.util.List;

public class Department {
    private List<Doctor> doctors;
    private List<Patient> patients;
    private List<Nurse> nurses;
    private String name;
    private int capasity;

    public Department(List<Doctor> doctors,
                      List<Patient> patients,
                      List<Nurse> nurses, String name, int capasity) {
        this.doctors = doctors;
        this.patients = patients;
        this.nurses = nurses;
        this.name = name;
        this.capasity = capasity;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public void setDoctors(List<Doctor> doctors) {
        this.doctors = doctors;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void setPatients(List<Patient> patients) {
        this.patients = patients;
    }

    public List<Nurse> getNurses() {
        return nurses;
    }

    public void setNurses(List<Nurse> nurses) {
        this.nurses = nurses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapasity() {
        return capasity;
    }

    public void setCapasity(int capasity) {
        this.capasity = capasity;
    }
}
