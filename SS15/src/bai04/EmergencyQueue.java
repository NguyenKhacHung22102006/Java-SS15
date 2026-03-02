package bai04;

import java.util.PriorityQueue;

public class EmergencyQueue {
    private PriorityQueue<EmergencyPatient> queue;

    public EmergencyQueue() {
        queue = new PriorityQueue<>((a, b) -> {
            // So sánh theo priority trước
            if (a.getPriority() != b.getPriority()) {
                return a.getPriority() - b.getPriority();
            }
            // Nếu cùng priority → FIFO theo arrivalTime
            return Long.compare(a.getArrivalTime(), b.getArrivalTime());
        });
    }

    // Thêm bệnh nhân
    public void addPatient(EmergencyPatient p) {
        queue.add(p);
        System.out.println("Đã thêm: " + p);
    }

    // Gọi khám
    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân!");
            return null;
        }
        EmergencyPatient p = queue.poll();
        System.out.println("Đang khám: " + p);
        return p;
    }

    // Hiển thị danh sách
    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }

        System.out.println("=== Danh sách chờ ===");
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
    }
}
