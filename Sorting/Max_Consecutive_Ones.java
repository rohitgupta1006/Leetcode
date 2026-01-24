package Sorting;
import java.util.*;

public class Max_Consecutive_Ones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // method call
        int result = findMaxConsecutiveOnes(arr);
        System.out.println(result);
        sc.close();
    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        int m = 0;
        int c = 0;

        for (int num : nums) {
            if (num == 1) {
                c++;
                m = Math.max(m, c);
            } else {
                c = 0;
            }
        }
        return m;
    }
}
