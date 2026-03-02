package bai05;

import java.util.Stack;

class EmergencyCase {
    String patientName; // Thay cho class Patient để đơn giản hóa
    Stack<TreatmentStep> steps = new Stack<>();

    public EmergencyCase(String patientName) {
        this.patientName = patientName;
    }

    public void addStep(TreatmentStep step) {
        steps.push(step);
    }

    public TreatmentStep undoStep() {
        if (!steps.isEmpty()) {
            return steps.pop();
        }
        return null;
    }

    public void displaySteps() {
        System.out.println("Lịch sử điều trị bệnh nhân " + patientName + ":");
        for (int i = steps.size() - 1; i >= 0; i--) {
            System.out.println(steps.get(i));
        }
    }
}