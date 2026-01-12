import java.util.HashSet;
import java.util.Set;

public class groupManagement {
    public static void main(String[] args) {
        Set<String> groupA = new HashSet<>();
        Set<String> groupB = new HashSet<>();

        groupA.add("Ali"); groupA.add("Maha"); groupA.add("Rima");
        groupB.add("Rima"); groupB.add("Omar"); groupB.add("Ali");

        Set<String> intersection = new HashSet<>(groupA);
        intersection.retainAll(groupB);
        System.out.println("Intersection (A et B) : " + intersection);

        Set<String> union = new HashSet<>(groupA);
        union.addAll(groupB);
        System.out.println("Union (A ou B) : " + union);
    }
}
