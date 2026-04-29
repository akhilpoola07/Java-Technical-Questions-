import java.util.Scanner;

public class LinearSearch {
    public static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // Return the index of the target element
            }
        }
        return -1; // Return -1 if target is not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask for array size
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        // Create and fill array
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Test with two keys
        int key = 21;
        System.out.println("Index of " + key + ": " + search(arr, key));

        key = 30;
        System.out.println("Index of " + key + ": " + search(arr, key));
    }
}