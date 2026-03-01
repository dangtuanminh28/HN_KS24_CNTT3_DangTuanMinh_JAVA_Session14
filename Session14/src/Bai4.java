import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Bai4 {
    public static void main(String[] args) {
        List<String> cases = new ArrayList<>();
        cases.add("Cúm A");
        cases.add("Sốt xuất huyết");
        cases.add("Cúm A");
        cases.add("Covid-19");
        cases.add("Cúm A");
        cases.add("Sốt xuất huyết");

        Map<String, Integer> report = new TreeMap<>();

        for (String disease : cases) {
            if (report.containsKey(disease)) {
                int currentCount = report.get(disease);
                report.put(disease, currentCount + 1);
            } else {
                report.put(disease, 1);
            }
        }

        System.out.println("Báo cáo Sở Y tế:");
        for (Map.Entry<String, Integer> entry : report.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}