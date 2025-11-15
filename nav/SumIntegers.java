import java.util.ArrayList;
import java.util.Scanner;

public class SumIntegers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Enter integers (type 'end' to finish):");

        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("end")) break;

            try {
                // Parsing string → int (primitive)
                int value = Integer.parseInt(input);

                // Autoboxing (int → Integer)
                numbers.add(value);

            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }

        int sum = 0;

        // Enhanced for-loop → Unboxing (Integer → int)
        for (Integer num : numbers) {
            sum += num;
        }

        System.out.println("Total Sum = " + sum);

        sc.close();
    }
}
