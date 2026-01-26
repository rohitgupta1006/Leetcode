package Sorting;

import java.util.*;

public class Minimum_Absolute_Difference {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];

    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    List<List<Integer>> result = minimumAbsDifference(arr);

    for (List<Integer> pair : result) {
      System.out.println(pair);
    }
  }

  public static List<List<Integer>> minimumAbsDifference(int[] arr) {
    Arrays.sort(arr);

    int minDiff = Integer.MAX_VALUE;
    for (int i = 0; i < arr.length - 1; i++) {
      minDiff = Math.min(minDiff, arr[i + 1] - arr[i]);
    }

    List<List<Integer>> res = new ArrayList<>();
    for (int i = 0; i < arr.length - 1; i++) {
      if (arr[i + 1] - arr[i] == minDiff) {
        res.add(Arrays.asList(arr[i], arr[i + 1]));
      }
    }
    return res;
  }
}
