import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Map<String, String> pills = new HashMap<>();
        pills.put("T01", "Paracetamol");
        pills.put("X90", "Vitamin A");
        pills.put("D32", "Decolgen");
        pills.put("B56", "Amoxicillin");

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã:");
        String id = sc.nextLine().trim();
        if (pills.containsKey(id)) {
            String name = pills.get(id);
            System.out.println("Tên thuốc: " + name);
        } else {
            System.err.println("Thuốc không tồn tại.");
        }
    }
}

