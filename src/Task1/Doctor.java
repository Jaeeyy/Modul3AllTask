package Task1;

public class Doctor {
    private static final double BONUS_RATE = 0.08;
    public String name;
    private int id;
    private double salary;
    private String specializaion;

    public Doctor(String name, int id, double salary, String specializaion){
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.specializaion = specializaion;
    }

    public void ApplyBonus(){
        salary += CalculateBonus();
        System.out.println("Bonus Applied ! New Salary : " + salary);
    }

    private double CalculateBonus() {
        double bonus = salary * BONUS_RATE;
        return bonus;
    }

    public void PrintDetails(){
        System.out.println("Doctor ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specializaion);
        System.out.println("Salary $ : " + salary);
    }

    public void updatespecialization(String newspecialization){
        specializaion = newspecialization;
        System.out.println("Specialization updated to: " + specializaion);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getSpecializaion() {
        return specializaion;
    }

    public void setSpecializaion(String specializaion) {
        this.specializaion = specializaion;
    }
}


class Patient{
    public String name;
    public int record_number;
    public Doctor doctor;
    public String disease;

    public Patient(String name, int record_number, Doctor doctor, String disease){
        this.name = name;
        this.record_number = record_number;
        this.doctor = doctor;
        this. disease = disease;
    }

    public void printPatientdetails(){
        System.out.println("Patient Name: " + name);
        System.out.println("Record Number: " + record_number);
        System.out.println("Disease: " + disease);
        System.out.println("Doctor in Charge: " +doctor.name);

    }

    public void updateDisease(String newDisease){
        disease = newDisease;
        System.out.println("Disease updated to: " + disease);
    }
}

class Hospital{
    public String hospitalname;
    public String Address;
    public Patient patient;

    public Hospital(String hospitalname, String Address, Patient patient){
        this.hospitalname = hospitalname;
        this.Address = Address;
        this.patient = patient;
    }

    public void printHospitalDetails(){
        System.out.println("Hospital Name: " +hospitalname);
        System.out.println("Address: " + Address);
        patient.printPatientdetails();
    }
}

class MainApp{
}