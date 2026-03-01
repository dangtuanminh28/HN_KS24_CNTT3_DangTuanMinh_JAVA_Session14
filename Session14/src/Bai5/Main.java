package Bai5;

import java.util.Comparator;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Comparator<Patient> priorityComparator = new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                if (p1.severity != p2.severity) {
                    return Integer.compare(p1.severity, p2.severity);
                }
                return Integer.compare(p1.arrivalTime, p2.arrivalTime);
            }
        };

        TreeSet<Patient> emergencyQueue = new TreeSet<>(priorityComparator);

        emergencyQueue.add(new Patient("A", 3, 480)); // 8:00
        emergencyQueue.add(new Patient("B", 1, 495)); // 8:15
        emergencyQueue.add(new Patient("C", 1, 485)); // 8:05

        System.out.println("=== THỨ TỰ ƯU TIÊN CẤP CỨU ===");
        for (Patient p : emergencyQueue) {
            System.out.println(p);
        }
    }
}
