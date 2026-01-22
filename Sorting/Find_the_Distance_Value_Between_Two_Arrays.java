package Sorting;
import java.util.*;

public class Find_the_Distance_Value_Between_Two_Arrays {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    int[] arr1=new int[n];
    int[] arr2=new int[m];
    for(int i=0;i<n;i++){
      arr1[i]=sc.nextInt();
    }
    for(int i=0;i<m;i++){
      arr2[i]=sc.nextInt();
    }
    int d=sc.nextInt();
    int distanceValue=findTheDistanceValue(arr1,arr2,d);
    System.out.println(distanceValue);
  }
  public static int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);    
        int e = 0;
        for (int val : arr1) 
        {
            if (distance_value(arr2, val - d, val + d)) 
            {
                e++;
            }
        }    
        
        return e;
    }
    private static boolean distance_value(int[] arr, int from, int x) {
        int start = 0;
        int end = arr.length - 1;
        
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] >= from && arr[mid] <= x) 
            {
                return false;
            } 
            else if (arr[mid] < from) 
            {
                start = mid + 1;
            } 
            else 
            {
                end = mid - 1;
            }
        }
        
        return true;
    }
  
}
