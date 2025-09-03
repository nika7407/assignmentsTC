package hexlet.code;

import hexlet.code.classes.Appointment;
import hexlet.code.classes.AppointmentService;
import hexlet.code.classes.Department;
import hexlet.code.classes.Doctor;
import hexlet.code.classes.Nurse;
import hexlet.code.classes.Patient;

import java.util.ArrayList;
import java.util.Date;


public class Main {
    public static void main(String[] args) {

        Department cardiology = new Department(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), "cardiology", 30);
        Department surgery = new Department(new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), "surgery", 20);

        Doctor doctor1 = new Doctor("luka", "tsintsadze", 45, "l.tsintsadze@hospital.ge", cardiology, "cardiologist", 15);
        Doctor doctor2 = new Doctor("ana", "gogoberidze", 38, "a.gogoberidze@hospital.ge", surgery, "surgeon", 12);
        Doctor doctor3 = new Doctor("nikoloz", "javakhishvili", 52, "n.javakhishvili@hospital.ge", cardiology, "cardiologist", 20);

        Patient patient1 = new Patient("nino", "kvaratskhelia", 32, "n.kvaratskhelia@email.ge",
                "pat001", new Date(), 3, false);
        Patient patient2 = new Patient("giorgi", "mamardashvili", 68, "g.mamardashvili@email.ge",
                "pat002", new Date(), 7, true);
        Patient patient3 = new Patient("mariam", "chikovani", 45, "m.chikovani@email.ge",
                "pat003", new Date(), 5, false);

        Nurse nurse1 = new Nurse("tamta", "lomtadze", 29, "t.lomtadze@hospital.ge", 5, cardiology, true);
        Nurse nurse2 = new Nurse("zaza", "shavishvili", 35, "z.shavishvili@hospital.ge", 8, surgery, false);


        cardiology.getDoctors().add(doctor1);
        cardiology.getDoctors().add(doctor3);
        cardiology.getNurses().add(nurse1);

        surgery.getDoctors().add(doctor2);
        surgery.getNurses().add(nurse2);


        Date appointment1Date = new Date(System.currentTimeMillis() + 86400000);
        Date appointment2Date = new Date(System.currentTimeMillis() + 172800000);

        Appointment appointment1 = AppointmentService.createAppointment(patient1, doctor1, appointment1Date);
        Appointment appointment2 = AppointmentService.createAppointment(patient2, doctor2, appointment2Date);
        Appointment appointment3 = AppointmentService.createAppointment(patient3, doctor3, new Date());


        AppointmentService.completeAppointment(appointment1);
        AppointmentService.completeAppointment(appointment3);
    }
}

