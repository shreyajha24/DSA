package Leetcode;
import java.util.HashSet;
import java.util.Set;
public class TotalNumbers {
    public static int totalNumbers(int[] digits) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < digits.length; i++) {
            // Hundreds digit cannot be 0
            if (digits[i] == 0) {
                continue;
            }
            for (int j = 0; j < digits.length; j++) {
                // Avoid using same index
                if (i == j) {
                    continue;
                }
                for (int k = 0; k < digits.length; k++) {
                    // Avoid using same index
                    if (k == i || k == j) {
                        continue;
                    }
                    // Form 3-digit number
                    int num = digits[i] * 100 + digits[j] * 10 + digits[k];
                    // Number must be even
                    if (num % 2 == 0) {
                        set.add(num);
                    }
                }
            }
        }
        return set.size();
    }
    public static void main(String[] args) {
        int[] digits = {2, 1, 3, 0};
        int ans = totalNumbers(digits);
        System.out.println("Total valid numbers: " + ans);
    }
}