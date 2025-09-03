package hexlet.code.classes;

import java.util.Date;

public class Patient extends Human {

    private String medicalId;
    private Date commitDate;
    private int difficultyScale;
    private boolean dnr;

    public Patient(String firstName,
                   String lastName,
                   int age, String email,
                   String medicalId,
                   Date commitDate,
                   int difficultyScale, boolean dnr) {
        super(firstName, lastName, age, email);
        this.medicalId = medicalId;
        this.commitDate = commitDate;
        this.difficultyScale = difficultyScale;
        this.dnr = dnr;
    }

    public void setMedicalId(String medicalId) {
        this.medicalId = medicalId;
    }

    public void setCommitDate(Date commitDate) {
        this.commitDate = commitDate;
    }

    public void setDifficultyScale(int difficultyScale) {
        if (difficultyScale < 0 || difficultyScale > 10) {
            System.out.println("incorrect difficulty");
            return;
        }
        this.difficultyScale = difficultyScale;
    }

    public void setDnr(boolean dnr) {
        this.dnr = dnr;
    }

    public String getMedicalId() {
        return medicalId;
    }

    public Date getCommitDate() {
        return commitDate;
    }

    public boolean isDnr() {
        return dnr;
    }

    public int getDifficultyScale() {
        return difficultyScale;
    }
}
