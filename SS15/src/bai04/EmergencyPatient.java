package bai04;

public class EmergencyPatient {
    private String id;
    private String name;
    private int priority; // 1: cấp cứu, 2: thường
    private long arrivalTime; // để giữ FIFO

    public EmergencyPatient(String id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrivalTime = System.nanoTime(); // thời điểm đến
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getPriority() { return priority; }
    public long getArrivalTime() { return arrivalTime; }

    @Override
    public String toString() {
        String type = (priority == 1) ? "Cấp cứu" : "Thường";
        return id + " - " + name + " (" + type + ")";
    }
}