package bAI01;

import java.util.Stack;

public class MedicalRecordHistory {
    private Stack<EditAction> history;

    public MedicalRecordHistory() {
        history = new Stack<>();
    }

    // Thêm chỉnh sửa
    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã thêm chỉnh sửa: " + action);
    }

    // Undo chỉnh sửa gần nhất
    public EditAction undoEdit() {
        if (history.isEmpty()) {
            System.out.println("Không có gì để undo!");
            return null;
        }
        EditAction removed = history.pop();
        System.out.println("Đã undo: " + removed);
        return removed;
    }

    // Xem chỉnh sửa gần nhất
    public EditAction getLatestEdit() {
        if (history.isEmpty()) {
            System.out.println("Stack rỗng!");
            return null;
        }
        return history.peek();
    }

    // Kiểm tra rỗng
    public boolean isEmpty() {
        return history.isEmpty();
    }

    // Hiển thị toàn bộ lịch sử
    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Chưa có chỉnh sửa nào.");
            return;
        }

        System.out.println("=== Lịch sử chỉnh sửa ===");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }
}