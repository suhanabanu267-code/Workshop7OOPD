package Workshop7part2;

public class Patient extends Person {
    public Patient(int personID, String name, int age, int patientID) {
        this.personID = personID;
        this.name = name;
        this.age = age;
    }

    public void bookAppointment(Doctor doctor, String date, String time) {
        System.out.println(name + " booked an appointment with Dr. " + doctor.getName() +
                           " on " + date + " at " + time);
    }

    public static void main(String[] args) {
        Doctor doc = new Doctor(201, "Dr. Ram", 45, 301, "Cardiology");
        Patient p = new Patient(101, "Suhana", 20, 501);
        p.bookAppointment(doc, "2026-01-05", "10:00 AM");
    }
}
