package bai05;

import java.util.LinkedList;
import java.util.Queue;

class EmergencyCaseQueue {
    Queue<EmergencyCase> cases = new LinkedList<>();

    public void addCase(EmergencyCase c) {
        cases.add(c);
    }

    public EmergencyCase getNextCase() {
        return cases.poll();
    }
}