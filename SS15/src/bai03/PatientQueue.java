package bai03;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {
    private Queue<Patient> queue;

    public PatientQueue() {
        queue = new LinkedList<>();
    }

    // Thêm bệnh nhân vào hàng đợi
    public void addPatient(Patient p) {
        queue.add(p);
        System.out.println("Đã thêm: " + p);
    }

    // Gọi bệnh nhân tiếp theo (FIFO)
    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân!");
            return null;
        }
        Patient p = queue.poll();
        System.out.println("Đang khám: " + p);
        return p;
    }

    // Xem bệnh nhân tiếp theo
    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi rỗng!");
            return null;
        }
        return queue.peek();
    }

    // Kiểm tra rỗng
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Hiển thị danh sách chờ
    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân đang chờ.");
            return;
        }

        System.out.println("=== Danh sách bệnh nhân chờ ===");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}