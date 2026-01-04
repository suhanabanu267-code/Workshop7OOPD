package Workshop7part2;

public class Treatment {
    private int treatmentID;
    private String type;
    private String description;

    public Treatment(int id, String type, String description) {
        this.treatmentID = id;
        this.type = type;
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    public void viewTreatmentDetails() {
        System.out.println("Treatment ID: " + treatmentID + ", Type: " + type +
                           ", Description: " + description);
    }

    public static void main(String[] args) {
        Treatment t = new Treatment(401, "Medication", "Take 1 pill daily");
        t.viewTreatmentDetails();
        t.updateDescription("Take 2 pills daily");
        t.viewTreatmentDetails();
    }
}
