import java.util.*;

public class BuggyExample {

    public static int findMax(int[] arr) {
        int max = 0; // BUG: fails if all numbers are negative
        for (int i = 0; i <= arr.length; i++) { // BUG: out of bounds (<=)
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] numbers = {-10, -20, -3, -50};

        int result = findMax(numbers);
        System.out.println("Max value: " + result);

        String text = null;
        if (text.equals("hello")) { // BUG: NullPointerException
            System.out.println("Hello found");
        }

        int x = 10 / 0; // BUG: ArithmeticException

        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        System.out.println(list.get(5)); // BUG: IndexOutOfBoundsException
    }
}
