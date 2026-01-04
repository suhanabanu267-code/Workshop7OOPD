package Workshop7part2;

public class Appointment {
    private int appointmentID;
    private String appointmentDate;
    private String appointmentTime;
    private Patient patient;

    public Appointment(int id, String date, String time, Patient patient) {
        this.appointmentID = id;
        this.appointmentDate = date;
        this.appointmentTime = time;
        this.patient = patient;
    }

    public void rescheduleAppointment(String newDate, String newTime) {
        this.appointmentDate = newDate;
        this.appointmentTime = newTime;
    }

    public void cancelAppointment() {
        System.out.println("Appointment " + appointmentID + " cancelled.");
    }

    public void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID + ", Patient: " + patient.name +
                           ", Date: " + appointmentDate + ", Time: " + appointmentTime);
    }

    public static void main(String[] args) {
        Patient p = new Patient(101, "Suhana", 20, 501);
        Appointment app = new Appointment(601, "2026-01-05", "10:00 AM", p);
        app.viewAppointmentDetails();
        app.rescheduleAppointment("2026-01-06", "11:00 AM");
        app.viewAppointmentDetails();
        app.cancelAppointment();
    }
}
