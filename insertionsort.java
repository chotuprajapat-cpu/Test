import java.util.*;

public class insertionSort {

    public static void insertionSort(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {
            int curr = numbers[i];
            int prev = i - 1;

            while (prev >= 0 && numbers[prev] > curr) {
                numbers[prev + 1] = numbers[prev];
                prev--;
            }
            numbers[prev + 1] = curr;
        }
    }

    public static void main(String args[]) {
        int numbers[] = {4, 1, 8, 7, 3, 2};
        insertionSort(numbers);
        System.out.println(Arrays.toString(numbers)); // ✅ Correct print
    }
}
