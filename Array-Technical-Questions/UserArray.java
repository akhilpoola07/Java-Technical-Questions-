import java.util.*;

public class UserArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 9};
        System.out.println("Max: " + findMax(arr));
        System.out.println("Min: " + findMin(arr));
        System.out.println("Total: " + findTotal(arr));
        System.out.println("Average: " + findAverage(arr));
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static int findTotal(int[] arr) {
        int total = 0;
        for (int num : arr) {
            total += num;
        }
        return total;
    }

    public static double findAverage(int[] arr) {
        return (double) findTotal(arr) / arr.length;
    }
}
//