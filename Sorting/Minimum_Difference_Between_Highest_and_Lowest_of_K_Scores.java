package Sorting;
import java.util.*;

public class Minimum_Difference_Between_Highest_and_Lowest_of_K_Scores {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();   

        int result = minimumDifference(arr, k); 
        System.out.println(result);
    }

    public static int minimumDifference(int[] nums, int k) {

        if (k == 1) return 0;  

        int n = nums.length;
        Arrays.sort(nums);

        int ans = Integer.MAX_VALUE;

        for (int i = 0; i + k <= n; i++) {
            ans = Math.min(ans, nums[i + k - 1] - nums[i]);
        }

        return ans;
    }
}
