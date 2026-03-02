package bai04;

public class Main {
    public static void main(String[] args) {
        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("BN01", "A", 2));
        eq.addPatient(new EmergencyPatient("BN02", "B", 1));
        eq.addPatient(new EmergencyPatient("BN03", "C", 2));
        eq.addPatient(new EmergencyPatient("BN04", "D", 1));

        System.out.println();
        eq.displayQueue();

        System.out.println("\nGọi khám:");
        eq.callNextPatient();
        eq.callNextPatient();
    }
}