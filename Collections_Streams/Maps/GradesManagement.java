import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GradesManagement {
    public static void main(String[] args) {
        Map<String, Double> grades = new HashMap<>();

        grades.put("Ahmed", 14.5);
        grades.put("Sara", 18.0);
        grades.put("Karim", 12.0);

        grades.put("Ahmed", grades.get("Ahmed") + 1.0);

        grades.remove("Karim");

        System.out.println("Class size : " + grades.size());

        double max = Collections.max(grades.values());
        double min = Collections.min(grades.values());
        double avg = grades.values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        System.out.println("Maximum: " + max + ", Minimum: " + min + ", Average: " + avg);

        boolean has20 = grades.containsValue(20.0);
        System.out.println("Is there a 20/20? " + has20);

        System.out.println("final List");
        grades.forEach((nom, grade) -> System.out.println("Student: " + nom + " | Grade: " + grade));
    }
}


