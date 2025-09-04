package hospital.administration;

import hospital.building.Department;

public class HospitalCatalogue {

    private Department[] departments;
    private Appointment[] appointments;

    public HospitalCatalogue(Department[] departments, Appointment[] appointments) {
        this.departments = departments;
        this.appointments = appointments;
    }

    public Department[] getDepartments() {
        return departments;
    }

    public void setDepartments(Department[] departments) {
        this.departments = departments;
    }

    public Appointment[] getAppointments() {
        return appointments;
    }

    public void setAppointments(Appointment[] appointments) {
        this.appointments = appointments;
    }
}
