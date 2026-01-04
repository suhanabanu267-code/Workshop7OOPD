package Workshop7part2;

public class Doctor extends Person {
    public Doctor(int personID, String name, int age, int doctorID, String department) {
        this.personID = personID;
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void seePatientDetails(Patient patient) {
        System.out.println("Doctor " + name + " is viewing details of " + patient.name);
    }

    public void prescribeTreatment(Patient patient, Treatment treatment) {
        System.out.println("Doctor " + name + " prescribed " + treatment.getType() +
                           " to " + patient.name);
    }

    public static void main(String[] args) {
        Doctor doc = new Doctor(201, "Dr. Ram", 45, 301, "Cardiology");
        Patient p = new Patient(101, "Suhana", 20, 501);
        Treatment t = new Treatment(401, "Medication", "Take 1 pill daily");
        doc.seePatientDetails(p);
        doc.prescribeTreatment(p, t);
    }
}
