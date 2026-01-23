package Sorting;
import java.util.*;
public class Maximum_Product_of_Two_Elements_in_an_Array {
  public static void  main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++)
    {
      arr[i]=sc.nextInt();
    }
    int result=maxProduct(arr);
    System.out.println(result);
  }
  public static int maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0;

        for (int n : nums) 
        {
            if (n > max1) {
                max2 = max1;
                max1 = n;
            } 
            else if (n > max2) {
                max2 = n;
            }
        }

        return (max1 - 1) * (max2 - 1);
    }
  
}
