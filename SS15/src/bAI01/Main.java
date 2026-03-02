package bAI01;

public class Main {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Thêm chẩn đoán: Viêm họng", "10:00"));
        history.addEdit(new EditAction("Cập nhật thuốc", "10:05"));
        history.addEdit(new EditAction("Sửa tuổi bệnh nhân", "10:10"));

        history.displayHistory();

        System.out.println("\nChỉnh sửa gần nhất: " + history.getLatestEdit());

        history.undoEdit();

        System.out.println("\nSau khi undo:");
        history.displayHistory();
    }
}
