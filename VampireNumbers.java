import java.util.*;

public class VampireNumbers {

    static boolean isVampire(int num) {
        String numStr = String.valueOf(num);
        int len = numStr.length();

        if (len % 2 != 0) return false;

        int half = len / 2;
        int start = (int) Math.pow(10, half - 1);
        int end = (int) Math.pow(10, half) - 1;

        char[] original = numStr.toCharArray();
        Arrays.sort(original);

        for (int i = start; i <= end; i++) {
            if (num % i == 0) {
                int j = num / i;

                if (j >= start && j <= end) {

                    // skip both trailing zero case
                    if (i % 10 == 0 && j % 10 == 0) continue;

                    String combined = String.valueOf(i) + String.valueOf(j);
                    char[] combinedArr = combined.toCharArray();
                    Arrays.sort(combinedArr);

                    if (Arrays.equals(original, combinedArr)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int count = 0;
        int num = 10;

        while (count < 100) {
            if (isVampire(num)) {
                System.out.println(num);
                count++;
            }
            num++;
        }
    }
}