package day2;
import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 4}; // sorted

        if (a.length == 0) {
            System.out.println("Unique count: 0");
            return;
        }

        int left = 0;
        for (int right = 1; right < a.length; right++) {
            if (a[right] != a[left]) {
                left++;
                a[left] = a[right];
            }
        }

        int uniqueCount = left + 1;
        System.out.println("Unique count: " + uniqueCount);
        System.out.println("Unique elements: " + Arrays.toString(Arrays.copyOf(a, uniqueCount)));
    }
}

