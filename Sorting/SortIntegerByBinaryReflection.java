package Sorting;

import java.util.Scanner;

public class SortIntegerByBinaryReflection {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];

    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    SortIntegerByBinaryReflection obj = new SortIntegerByBinaryReflection();
    obj.sortByReflection(arr);

    for (int x : arr) {
      System.out.print(x + " ");
    }
    sc.close();
  }

  // helper function
  int reverseBinary(int num) {
    String bin = Integer.toBinaryString(num);
    String rev = new StringBuilder(bin).reverse().toString();
    return Integer.parseInt(rev, 2);
  }

  public int[] sortByReflection(int[] nums) {
    int n = nums.length;

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n - 1; j++) {

        int a = reverseBinary(nums[j]);
        int b = reverseBinary(nums[j + 1]);

        if (a > b || (a == b && nums[j] > nums[j + 1])) {
          int temp = nums[j];
          nums[j] = nums[j + 1];
          nums[j + 1] = temp;
        }
      }
    }
    return nums;
  }
}
