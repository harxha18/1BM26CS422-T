import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor Assigned: " + doctorAssigned);
    }
}

public class P11_HospitalPatientGenerics {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Alphanumeric Patient ID: ");
        String id1 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc1 = br.readLine();

        PatientRecord<String, String> rec1 = new PatientRecord<>();
        rec1.addRecord(id1, doc1);

        System.out.print("\nEnter Numeric Patient ID: ");
        String id2 = br.readLine();
        System.out.print("Enter Doctor Name: ");
        String doc2 = br.readLine();

        PatientRecord<String, String> rec2 = new PatientRecord<>();
        rec2.addRecord(id2, doc2);

        System.out.println("\n--- Hospital Patient Records ---");
        rec1.displayRecord();
        rec2.displayRecord();
    }
}
