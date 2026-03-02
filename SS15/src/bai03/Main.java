package bai03;

public class Main {
    public static void main(String[] args) {
        PatientQueue pq = new PatientQueue();

        pq.addPatient(new Patient("BN01", "Nguyen Van A", 30));
        pq.addPatient(new Patient("BN02", "Tran Thi B", 25));
        pq.addPatient(new Patient("BN03", "Le Van C", 40));

        System.out.println();
        pq.displayQueue();

        System.out.println("\nBệnh nhân sắp khám: " + pq.peekNextPatient());

        System.out.println();
        pq.callNextPatient();

        System.out.println("\nDanh sách sau khi gọi:");
        pq.displayQueue();
    }
}
