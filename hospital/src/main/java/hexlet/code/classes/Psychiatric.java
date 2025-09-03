package hexlet.code.classes;

import java.util.List;

public class Psychiatric extends Department {

    public Psychiatric(List<Doctor> doctors, List<Patient> patients, List<Nurse> nurses, String name, int capasity) {
        super(doctors, patients, nurses, name, capasity);
    }

    private List<Patient> commitefPatients;
    private boolean isAggresive;

    public Psychiatric(List<Doctor> doctors,
                       List<Patient> patients,
                       List<Nurse> nurses,
                       String name, int capasity,
                       List<Patient> commitefPatients, boolean isAggresive) {

        super(doctors, patients, nurses, name, capasity);
        this.commitefPatients = commitefPatients;
        this.isAggresive = isAggresive;
    }

    public List<Patient> getCommitefPatients() {
        return commitefPatients;
    }

    public void setCommitefPatients(List<Patient> commitefPatients) {
        this.commitefPatients = commitefPatients;
    }

    public boolean isAggresive() {
        return isAggresive;
    }

    public void setAggresive(boolean aggresive) {
        isAggresive = aggresive;
    }
}
