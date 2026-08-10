
/// max and min
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class C009 {
    public static void main(String[] args) {
        // Create an ArrayList with the given elements
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 40, 50));
	Iterator<Integer> iterator = numbers.iterator();
	int max = iterator.next();
        int min = max;

        // Traverse through the rest of the elements
        while (iterator.hasNext()) {
            int current = iterator.next();
            if (current > max) {
                max = current;
            }
            if (current < min) {
                min = current;
            }
        }

        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}