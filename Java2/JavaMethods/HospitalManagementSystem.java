abstract class Patient {
    private int patientId;
    private String name;
    private int age;

    Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    int getPatientId() {
        return patientId;
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }

    public void getPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    abstract double calculateBill();
}

interface MedicalRecord {
    void addRecord(String record);
    void viewRecords();
}

class InPatient extends Patient implements MedicalRecord {
    private int daysAdmitted;
    private double dailyRate;
    private String diagnosis;
    private String[] records = new String[100];
    private int recordCount = 0;

    InPatient(int patientId, String name, int age, int daysAdmitted, double dailyRate, String diagnosis) {
        super(patientId, name, age);
        this.daysAdmitted = daysAdmitted;
        this.dailyRate = dailyRate;
        this.diagnosis = diagnosis;
    }

    double calculateBill() {
        return daysAdmitted * dailyRate;
    }

    public void addRecord(String record) {
        if (recordCount < records.length) {
            records[recordCount++] = record;
            System.out.println("Record added: " + record);
        }
    }

    public void viewRecords() {
        System.out.println("Medical Records for " + getName() + ":");
        for (int i = 0; i < recordCount; i++) {
            System.out.println("- " + records[i]);
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }
}

class OutPatient extends Patient implements MedicalRecord {
    private double consultationFee;
    private String diagnosis;
    private String[] records = new String[100];
    private int recordCount = 0;

    OutPatient(int patientId, String name, int age, double consultationFee, String diagnosis) {
        super(patientId, name, age);
        this.consultationFee = consultationFee;
        this.diagnosis = diagnosis;
    }

    double calculateBill() {
        return consultationFee;
    }

    public void addRecord(String record) {
        if (recordCount < records.length) {
            records[recordCount++] = record;
            System.out.println("Record added: " + record);
        }
    }

    public void viewRecords() {
        System.out.println("Medical Records for " + getName() + ":");
        for (int i = 0; i < recordCount; i++) {
            System.out.println("- " + records[i]);
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {
        Patient p1 = new InPatient(101, "Alice", 45, 5, 2000, "Appendicitis");
        p1.getPatientDetails();
        System.out.println("Diagnosis: " + ((InPatient)p1).getDiagnosis());
        System.out.println("Total Bill: $" + p1.calculateBill());
        ((MedicalRecord)p1).addRecord("Surgery successful");
        ((MedicalRecord)p1).addRecord("Recovery in progress");
        ((MedicalRecord)p1).viewRecords();
        System.out.println("---------------------------------");

        Patient p2 = new OutPatient(102, "Bob", 30, 500, "Flu");
        p2.getPatientDetails();
        System.out.println("Diagnosis: " + ((OutPatient)p2).getDiagnosis());
        System.out.println("Total Bill: $" + p2.calculateBill());
        ((MedicalRecord)p2).addRecord("Prescribed medication");
        ((MedicalRecord)p2).viewRecords();
        System.out.println("---------------------------------");
    }
}
