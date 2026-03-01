package Bai6;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Patient> patients = Arrays.asList(
                new Patient("Lan", 30, "Tim mạch"),
                new Patient("Hùng", 45, "Nội tiết"),
                new Patient("Mai", 28, "Tim mạch")
        );

        Map<String, List<Patient>> map = new HashMap<>();

        for (Patient p : patients) {
            map.computeIfAbsent(p.department, k -> new ArrayList<>()).add(p);
        }

        for (Map.Entry<String, List<Patient>> entry : map.entrySet()) {
            System.out.println("Khoa " + entry.getKey() + " -> " + entry.getValue());
        }

        String maxDept = null;
        int maxCount = 0;

        for (Map.Entry<String, List<Patient>> entry : map.entrySet()) {
            if (entry.getValue().size() > maxCount) {
                maxCount = entry.getValue().size();
                maxDept = entry.getKey();
            }
        }

        System.out.println("Khoa " + maxDept + " đang đông nhất (" + maxCount + " bệnh nhân)");
    }
}
