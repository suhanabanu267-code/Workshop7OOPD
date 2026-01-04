package Workshop7part2;

public class Person {
    protected int personID;
    protected String name;
    protected int age;
    protected String gender;
    protected String address;
    protected String contactDetails;

    public void viewPersonalDetails() {
        System.out.println("ID: " + personID + ", Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Person p = new Person();
        p.personID = 1;
        p.name = "Suhana";
        p.age = 20;
        p.viewPersonalDetails();
    }
}
