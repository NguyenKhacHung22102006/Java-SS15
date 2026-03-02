package bai05;

public class Main {
    public static void main(String[] args) {
        EmergencyCaseQueue hospitalQueue = new EmergencyCaseQueue();

        System.out.println("--- TIẾP NHẬN BỆNH NHÂN ---");
        EmergencyCase case1 = new EmergencyCase("Nguyễn Văn A");
        EmergencyCase case2 = new EmergencyCase("Trần Thị B");

        hospitalQueue.addCase(case1);
        hospitalQueue.addCase(case2);
        System.out.println("Đã thêm bệnh nhân A và B vào hàng đợi.\n");
        System.out.println("--- ĐANG XỬ LÝ BỆNH NHÂN ĐẦU TIÊN ---");
        EmergencyCase currentCase = hospitalQueue.getNextCase();

        if (currentCase != null) {
            currentCase.addStep(new TreatmentStep("Tiếp nhận & Đo huyết áp", "08:00"));
            currentCase.addStep(new TreatmentStep("Xét nghiệm máu", "08:15"));
            currentCase.addStep(new TreatmentStep("Tiêm thuốc giảm đau (NHẦM)", "08:20"));
            System.out.println("Vừa thêm bước: Tiêm thuốc giảm đau (NHẦM)");
            System.out.println("=> Phát hiện sai sót, đang thực hiện Hoàn tác (Undo)...");
            TreatmentStep undone = currentCase.undoStep();
            if (undone != null) {
                System.out.println("Đã hủy bước: " + undone.description);
            }
            currentCase.addStep(new TreatmentStep("Truyền nước biển", "08:25"));
            System.out.println("\n--- KẾT QUẢ ĐIỀU TRỊ ---");
            currentCase.displaySteps();
        }
        System.out.println("\nBệnh nhân tiếp theo đang chờ: " + hospitalQueue.getNextCase().patientName);
    }
}