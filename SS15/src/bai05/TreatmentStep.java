package bai05;

class TreatmentStep {
    String description;
    String time;

    public TreatmentStep(String description, String time) {
        this.description = description;
        this.time = time;
    }

    @Override
    public String toString() {
        return "[" + time + "] " + description;
    }
}