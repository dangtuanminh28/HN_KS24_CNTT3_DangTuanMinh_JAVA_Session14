import java.util.LinkedHashSet;
import java.util.Set;

public class Bai3 {
    public static void main(String[] args) {
        Set<String> setA = new LinkedHashSet<>();
        Set<String> setB = new LinkedHashSet<>();

        setA.add("Aspirin");
        setA.add("Caffeine");
        setA.add("Paracetamol");

        setB.add("Penicillin");
        setB.add("Aspirin");
        setB.add("Pollen");

        Set<String> allergyPills = new LinkedHashSet<>(setA);
        allergyPills.retainAll(setB);

        Set<String> safePills = new LinkedHashSet<>(setA);
        safePills.removeAll(setB);

        System.out.println("Thuốc: " + setA);
        System.out.println("Dị ứng: " + setB);
        System.out.println("----------------------");
        System.out.println("Cảnh báo dị ứng: " + allergyPills);
        System.out.println("Thành phần an toàn: " + safePills);
    }
}
