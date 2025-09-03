package hexlet.code.classes;

import java.util.Date;

public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private Date date;
    private boolean isFinished;

    public Appointment(Patient patient, Doctor doctor, Date date, boolean isFinished) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.isFinished = isFinished;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public boolean isFinished() {
        return isFinished;
    }

    public void setFinished(boolean finished) {
        isFinished = finished;
    }
}
